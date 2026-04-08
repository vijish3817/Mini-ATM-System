package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.TransactionDAO;
import dao.UserDAO;
import model.User;

@WebServlet("/WithdrawServlet")
public class WithdrawServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("login.jsp?msg=SessionExpired");
            return;
        }

        User u = (User) session.getAttribute("user");
        String amtStr = req.getParameter("amount");

        if (amtStr == null || amtStr.isEmpty()) {
            res.sendRedirect("withdraw.jsp?msg=Empty");
            return;
        }

        double amt;
        try {
            amt = Double.parseDouble(amtStr);

            if (amt <= 0) {
                res.sendRedirect("withdraw.jsp?msg=InvalidAmount");
                return;
            }

        } catch (NumberFormatException e) {
            res.sendRedirect("withdraw.jsp?msg=InvalidInput");
            return;
        }

        UserDAO dao = new UserDAO();

        
        boolean success = dao.processTransaction(
                u.getAccountNumber(), 
                amt, 
                "WITHDRAW"
        );

        if (!success) {
            res.sendRedirect("withdraw.jsp?msg=NoBalance");
            return;
        }

 
        double newBalance = dao.getBalance(u.getAccountNumber());
        u.setBalance(newBalance);
        session.setAttribute("user", u);


        TransactionDAO tdao = new TransactionDAO();
        tdao.save(u.getAccountNumber(), TransactionDAO.TYPE_WITHDRAW, amt);

        
        res.sendRedirect("ReceiptServlet?type=withdraw&amount=" + amt);
    }
}