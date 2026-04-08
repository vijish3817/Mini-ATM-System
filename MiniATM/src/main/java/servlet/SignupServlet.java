package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.http.HttpServlet;

import dao.UserDAO;
import model.User;
@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String account = req.getParameter("accountnumber");
        String card = req.getParameter("cardnumber");
        String pin = req.getParameter("pin");
        String expirydate = req.getParameter("expirydate");
        String cvv = req.getParameter("cvv");


        if (account == null || !account.matches("\\d{12}")) {
            res.getWriter().println("Account number must be 12 digits");
            return;
        }

        if (card == null || !card.matches("\\d{16}")) {
            res.getWriter().println("Card number must be 16 digits");
            return;
        }

        if (pin == null || !pin.matches("\\d{4}")) {
            res.getWriter().println("PIN must be 4 digits");
            return;
        }

        if (cvv == null || !cvv.matches("\\d{3}")) {
            res.getWriter().println("CVV must be 3 digits");
            return;
        }

        UserDAO udao = new UserDAO();
        User u = udao.signup(username, account, card, expirydate,pin, cvv);

        if (u != null) {
           
            HttpSession session = req.getSession();
            session.setAttribute("user", u);
            res.sendRedirect("login.jsp");
        } else {
          
            req.setAttribute("error", "Signup Failed. Please try again.");
            req.getRequestDispatcher("signup.jsp").forward(req, res);
        }
    }
}