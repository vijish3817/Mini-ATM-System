package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.UserDAO;
import model.User;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String acc = req.getParameter("account");
        String pin = req.getParameter("pin");

        if (acc == null || pin == null || acc.isEmpty() || pin.isEmpty()) {
            res.sendRedirect("login.jsp?msg=EmptyFields");
            return;
        }

        UserDAO dao = new UserDAO();
        User u = dao.login(acc, pin);

        if (u != null) {
            HttpSession session = req.getSession();
            session.setAttribute("user", u);
            session.setMaxInactiveInterval(300); // 5 min

            res.sendRedirect("dashboard.jsp");
        } else {
            res.sendRedirect("login.jsp?msg=Invalid");
        }
    }
    
}