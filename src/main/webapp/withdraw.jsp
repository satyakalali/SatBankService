<!DOCTYPE html>
<html>
<head>
    <title>NewBank - Withdraw</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        .form-group { margin-bottom: 10px; }
        input[type="number"] { padding: 5px; width: 200px; }
        input[type="submit"] { padding: 8px 16px; background-color: #FF9800; color: white; border: none; cursor: pointer; }
        .error { color: red; }
        a { margin-top: 20px; display: inline-block; padding: 8px 16px; background-color: #2196F3; color: white; text-decoration: none; }
    </style>
</head>
<body>
    <h1>Withdraw Money</h1>
    <p>Welcome, <%= session.getAttribute("username") %>!</p>

    <% if (request.getAttribute("errorMessage") != null) { %>
        <p class="error"><%= request.getAttribute("errorMessage") %></p>
    <% } %>

    <form action="withdraw" method="post">
        <div class="form-group">
            <label for="amount">Withdraw Amount:</label>
            <input type="number" id="amount" name="amount" step="0.01" min="0.01" required>
        </div>
        <input type="submit" value="Withdraw">
    </form>

    <a href="dashboard.jsp">Back to Dashboard</a>
</body>
</html>
