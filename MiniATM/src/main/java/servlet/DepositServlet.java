package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.TransactionDAO;
import dao.UserDAO;
import model.User;

@WebServlet("/DepositServlet")
public class DepositServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("login.jsp");
            return;
        }

        User u = (User) session.getAttribute("user");
        double amt;

        try {
            amt = Double.parseDouble(req.getParameter("amount"));
        } catch (NumberFormatException e) {
            res.sendRedirect("deposit.jsp?msg=InvalidAmount");
            return;
        }

        if (amt <= 0) {
            res.sendRedirect("deposit.jsp?msg=InvalidAmount");
            return;
        }

        UserDAO dao = new UserDAO();

        
        boolean success = dao.processTransaction(
                u.getAccountNumber(),
                amt,
                "DEPOSIT"
        );

        if (!success) {
            res.sendRedirect("deposit.jsp?msg=Error");
            return;
        }

       
        double newBalance = dao.getBalance(u.getAccountNumber());

        
        u.setBalance(newBalance);
        session.setAttribute("user", u);

        
        TransactionDAO tdao = new TransactionDAO();
        tdao.save(u.getAccountNumber(), TransactionDAO.TYPE_DEPOSIT, amt);

        res.sendRedirect("ReceiptServlet?type=deposit&amount=" + amt);
    }
}