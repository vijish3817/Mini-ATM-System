package model;
import javax.servlet.ServletContextListener;
import javax.servlet.ServletContextEvent;
import javax.servlet.annotation.WebListener;

import java.sql.Driver;
import java.sql.DriverManager;
import java.util.Enumeration;

import com.mysql.cj.jdbc.AbandonedConnectionCleanupThread;

@WebListener
public class AppContextListener implements ServletContextListener {

    @Override
    public void contextDestroyed(ServletContextEvent sce) {

        
        try {
            AbandonedConnectionCleanupThread.checkedShutdown();
            System.out.println("✅ MySQL cleanup thread stopped");
        } catch (Exception e) {
            e.printStackTrace();
        }

   
        try {
            Enumeration<Driver> drivers = DriverManager.getDrivers();
            while (drivers.hasMoreElements()) {
                Driver driver = drivers.nextElement();
                DriverManager.deregisterDriver(driver);
                System.out.println("✅ JDBC Driver deregistered: " + driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}