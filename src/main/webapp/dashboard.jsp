<!DOCTYPE html>
<html>
<head>
    <title>NewBank - Dashboard</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        .menu { margin: 20px 0; }
        .menu a { margin-right: 20px; padding: 8px 16px; background-color: #2196F3; color: white; text-decoration: none; }
        .message { color: green; }
        .logout { margin-top: 20px; }
    </style>
</head>
<body>
    <h1>NewBank Dashboard</h1>
    <p>Welcome, <%= session.getAttribute("username") %>!</p>

    <% if (request.getAttribute("message") != null) { %>
        <p class="message"><%= request.getAttribute("message") %></p>
    <% } %>

    <div class="menu">
        <a href="balance">Check Balance</a>
        <a href="deposit.jsp">Deposit</a>
        <a href="withdraw.jsp">Withdraw</a>
    </div>

    <div class="logout">
        <a href="logout">Logout</a>
    </div>
</body>
</html>
