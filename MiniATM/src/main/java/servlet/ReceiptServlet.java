package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/ReceiptServlet")
public class ReceiptServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("login.jsp");
            return;
        }

        String type = req.getParameter("type");
        String amount = req.getParameter("amount");

        
        model.User u = (model.User) session.getAttribute("user");

        
        req.setAttribute("username", u.getUsername());
        req.setAttribute("account", u.getAccountNumber());
        req.setAttribute("type", type);
        req.setAttribute("amount", amount);

        
        req.setAttribute("balance", u.getBalance());

        java.text.SimpleDateFormat sdf =
            new java.text.SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        req.setAttribute("datetime", sdf.format(new java.util.Date()));

        req.getRequestDispatcher("receipt.jsp").forward(req, res);
    }
}