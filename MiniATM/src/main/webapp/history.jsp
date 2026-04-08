<%@ page import="java.sql.*" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<html>
<head>
<style>
*{
font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;
}
body {
    margin: 0;
    
    background: linear-gradient(135deg, #003973, #E5E5BE);
    padding: 20px;
}

h2 {
    text-align: center;
    color: white;
    margin-bottom: 20px;
}

.table-box {
    max-width: 700px;
    margin: auto;
    background: rgba(255, 255, 255, 0.2);
    backdrop-filter: blur(12px);
    padding: 20px;
    border-radius: 15px;
}

table {
    width: 100%;
    border-collapse: collapse;
    background: white;
}

th {
    background: #003973;
    color: white;
    padding: 12px;
}

td {
    padding: 10px;
    border-bottom: 1px solid #ddd;
}

tr:nth-child(even) {
    background: #f2f2f2;
}

tr:hover {
    background: #e0f7fa;
}

a {
    display: inline-block;
    margin-top: 15px;
    padding: 10px 20px;
    border-radius: 8px;
    text-decoration: none;
    background: linear-gradient(to right, #11998e, #38ef7d);
    color: white;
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
<c:if test="${empty sessionScope.user}">
    <c:redirect url="login.jsp"/>
</c:if>

<h2>Transaction History</h2>

<div class="table-box">
    <table>
        <tr>
            <th>ID</th>
            <th>Type</th>
            <th>Amount</th>
            <th>Date</th>
        </tr>

    
        <c:forEach var="t" items="${transactions}">    
        <tr>
                <td>${t.id}</td>
                <td>${t.type}</td>
                <td>${t.amount}</td>
                <td>
    <fmt:formatDate value="${t.date}" pattern="dd-MM-yyyy HH:mm"/>
</td>
            </tr>
        </c:forEach>

       
        <c:if test="${empty transactions}">
            <tr>
                <td colspan="4" style="text-align:center;">
                    No transactions found
                </td>
            </tr>
        </c:if>

    </table>

    <a href="dashboard.jsp">Back</a>
</div>

</body>
</html>