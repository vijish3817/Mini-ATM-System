<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
<title>Receipt</title>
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
    background:white;
    padding:20px;
    border-radius:10px;
    box-shadow:0 0 10px rgba(0,0,0,0.2);
    width:300px;
    text-align:center;
}
button {
    margin-top:15px;
    padding:10px;
    width:100%;
    background:green;
    color:white;
    border:none;
    border-radius:5px;
    cursor:pointer;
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
    <h2>Transaction Receipt</h2>
    <p><b>Name:</b> ${username}</p>
    <p><b>Account:</b> ${account}</p>
    <p><b>${type} Amount:</b> ₹${amount}</p>
    <p><b>Available Balance:</b> ₹${balance}</p>
    <p><b>Date & Time:</b> ${datetime}</p>
    <p><b>Status:</b> Success ✅</p>
    <form action="dashboard.jsp">
        <button>OK</button>
    </form>
</div>

</body>
</html>
