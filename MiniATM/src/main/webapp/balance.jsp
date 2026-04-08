<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>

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


.card {
    width: 320px;
    padding: 30px;
    border-radius: 20px;
    text-align: center;

 
    background: rgba(255, 255, 255, 0.2);
    backdrop-filter: blur(12px);
    -webkit-backdrop-filter: blur(12px);

    box-shadow: 0 10px 30px rgba(0,0,0,0.3);
    border: 1px solid rgba(255,255,255,0.3);
}


.card h2 {
    color: #ffffff;
    margin-bottom: 15px;
    font-weight: 600;
}


.card h1 {
    font-size: 36px;
    color: #00ffcc;
    margin: 20px 0;
    letter-spacing: 2px;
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
<div class="card">

<h2>Your Balance</h2>

<h1>${balance}</h1>

<a href="dashboard.jsp">Back</a>

</div>

</body>
</html>