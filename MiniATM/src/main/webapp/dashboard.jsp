<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
<title>ATM Machine</title>
<style>
*{
font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;
}
body {
    margin: 0;
    
    background: linear-gradient(135deg, #003973, #E5E5BE);
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
}


.atm {
    width: 340px;
    padding: 25px;
    border-radius: 20px;
    text-align: center;

    /* Glass effect */
    background: rgba(255, 255, 255, 0.2);
    backdrop-filter: blur(12px);
    -webkit-backdrop-filter: blur(12px);

    box-shadow: 0 10px 30px rgba(0,0,0,0.3);
    border: 1px solid rgba(255,255,255,0.3);
}

.title h2 {
    color: #ffffff;
    margin-bottom: 15px;
    font-weight: 600;
}

.screen {
    background: #000;
    color: #00ff88;
    padding: 18px;
    border-radius: 12px;
    font-family: 'Courier New', monospace;
    margin-bottom: 20px;
    letter-spacing: 1px;
}


.buttons {
    display: grid;
    grid-template-columns: 1fr 1fr;
    gap: 12px;
}


.btn-grad {
    padding: 12px;
    border: none;
    border-radius: 10px;
    background: linear-gradient(to right, #11998e, #38ef7d);
    color: white;
    font-size: 14px;
    cursor: pointer;
    transition: 0.3s;
}


.btn-grad:hover {
    transform: translateY(-2px);
    box-shadow: 0 5px 15px rgba(0,0,0,0.3);
}


.btn-grad:last-child {
    grid-column: span 2;
    background: linear-gradient(to right, #ff416c, #ff4b2b);
}

/* Click effect */
.btn-grad:active {
    transform: scale(0.95);
}


@media (max-width: 480px) {
    .atm {
        width: 90%;
    }

    .buttons {
        grid-template-columns: 1fr;
    }

    .btn-grad:last-child {
        grid-column: span 1;
    }
}
</style>

</head>
<body>
<%
response.setHeader("Cache-Control","no-cache, no-store, must-revalidate");
response.setHeader("Pragma","no-cache");
response.setDateHeader("Expires", 0);

if(session.getAttribute("user")==null){
    response.sendRedirect("login.jsp");
}
%>
 

    <div class="atm">
        <div class="title">
            <h2>MINI ATM MACHINE</h2>
        </div>
        <div class="screen">
            Welcome <b>${user.username}</b><br><br>
            Select Transaction
        </div>
        <div class="buttons">
            <button class="btn-grad" onclick="location.href='deposit.jsp'">Deposit</button>
            <button class="btn-grad" onclick="location.href='withdraw.jsp'">Withdraw</button>
            <button class="btn-grad" onclick="location.href='BalanceServlet'">Balance</button>
            <button class="btn-grad" onclick="location.href='HistoryServlet'">History</button>
            <button class="btn-grad" onclick="location.href='LogoutServlet'">Logout</button>
        </div>
    </div>

</body>
</html>