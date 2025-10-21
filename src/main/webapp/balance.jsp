<!DOCTYPE html>
<html>
<head>
    <title>NewBank - Balance</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        .balance { font-size: 24px; color: blue; }
        a { margin-right: 20px; padding: 8px 16px; background-color: #2196F3; color: white; text-decoration: none; }
    </style>
</head>
<body>
    <h1>Account Balance</h1>
    <p>Welcome, <%= session.getAttribute("username") %>!</p>
    <p class="balance">Current Balance: $<%= request.getAttribute("balance") %></p>

    <a href="dashboard.jsp">Back to Dashboard</a>
</body>
</html>
