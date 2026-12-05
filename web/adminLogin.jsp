<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Admin Login</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body class="form-page admin-login-page">
        <div class="profile-card">
            <header class="page-header">
                <div class="header-box">
                    <h1>ADMIN LOGIN</h1>
                    <div class="welcome-text"><p>Login to update and delete student profiles</p></div>
                </div>
            </header>
            <div class="form-container">
                <% if (request.getAttribute("error") != null) { %>
                    <p class="login-error" role="alert">Invalid username or password.</p>
                <% } %>
                <form action="<%= request.getContextPath() %>/AdminLoginServlet" method="POST">
                    <div class="form-group">
                        <label for="username">Username</label>
                        <input type="text" id="username" name="username" autocomplete="username" required>
                    </div>
                    <div class="form-group">
                        <label for="password">Password</label>
                        <input type="password" id="password" name="password" autocomplete="current-password" required>
                    </div>
                    <div class="button-group">
                        <button type="submit" class="submit-btn">Login</button>
                        <a href="dashboard.jsp" class="back-btn">Back to Dashboard</a>
                    </div>
                </form>
            </div>
        </div>
    </body>
</html>
