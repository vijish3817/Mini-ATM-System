package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.TransactionDAO;
import model.Transaction;
import model.User;

@WebServlet("/HistoryServlet")
public class HistoryServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        res.setHeader("Pragma", "no-cache");
        res.setDateHeader("Expires", 0);

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("login.jsp");
            return;
        }

        User u = (User) session.getAttribute("user");

        
        TransactionDAO dao = new TransactionDAO();
        List<Transaction> list = dao.getTransactions(u.getAccountNumber());

        
        req.setAttribute("transactions", list);

        RequestDispatcher rd = req.getRequestDispatcher("history.jsp");
        rd.forward(req, res);
    }
}