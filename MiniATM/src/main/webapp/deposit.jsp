<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
<title>Deposit</title>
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


.box {
    width: 320px;
    background: rgba(255, 255, 255, 0.2);
    backdrop-filter: blur(12px);
    -webkit-backdrop-filter: blur(12px);
    padding: 25px;
    border-radius: 15px;
    text-align: center;
    box-shadow: 0 10px 30px rgba(0,0,0,0.3);
    border: 1px solid rgba(255,255,255,0.3);
}


.box h2 {
    margin-bottom: 20px;
    color: #ffffff;
    font-weight: 600;
}


input {
    width: 100%;
    padding: 12px;
    border-radius: 8px;
    border: none;
    outline: none;
    margin-bottom: 15px;
    font-size: 14px;
}


button {
    width: 100%;
    padding: 12px;
    border: none;
    border-radius: 8px;
    background: linear-gradient(to right, #11998e, #38ef7d);
    color: white;
    font-size: 15px;
    cursor: pointer;
    transition: 0.3s;
}


button:hover {
    transform: translateY(-2px);
    box-shadow: 0 5px 15px rgba(0,0,0,0.3);
}


a {
    display: inline-block;
    margin-top: 15px;
    padding: 10px 20px;
    border-radius: 8px;
    text-decoration: none;
    background: linear-gradient(to right, #11998e, #38ef7d);
    color: white;
    font-size: 14px;
    transition: 0.3s;
}


a:hover {
    transform: translateY(-2px);
    box-shadow: 0 5px 15px rgba(0,0,0,0.3);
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
<div class="box">

<h2>Deposit Money</h2>

<form action="DepositServlet" method="post">

<input type="number" name="amount" placeholder="Amount">

<button>Deposit</button>

</form>

<a href="dashboard.jsp">Back</a>

</div>

</body>
</html>