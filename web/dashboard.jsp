<%-- 
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Personal Profile Dashboard</title>
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body class="dashboard-page">
        <div class="dashboard-shell">
            <!-- dashboard header -->
            <header class="dashboard-header">
                <div class="dashboard-header-inner">
                    <h1>PERSONAL PROFILE</h1>
                    <p>Personal Profile Web Application</p>
                </div>
            </header>
            
             <!-- dashboard content -->
            <main class="dashboard-content">
                <div class="dashboard-welcome">
                    <h2>Welcome to Your Dashboard!</h2>
                    <p>
                        Register and view student personal information.
                    </p>
                </div>
                
                <!-- dashboard navigation cards -->
                <section class="dashboard-grid">
                    <!-- my profile -->
                    <a href="<%= request.getContextPath() %>/ProfileServlet" class="dashboard-card">
                        <br>
                        <h3>My Profile</h3>
                        <p>View your submitted personal information.</p>
                        <span>View Profile &rarr;</span>
                    </a>                    
                    <!-- register without login -->
                    <a href="index.html" class="dashboard-card">
                        <br>
                        <h3>Register Profile</h3>
                        <p>Register your personal information.</p>
                        <span>Register &rarr;</span>
                    </a>
                    <!-- view all student profiles -->
                    <a href="<%= request.getContextPath() %>/ProfileServlet?action=viewAll" class="dashboard-card">
                        <br>
                        <h3>All Student Profiles</h3>
                        <p>View all student records stored in the database.</p>
                        <span>View All Profiles &rarr;</span>
                    </a>
                </section>
                <div class="admin-navigation">
                    <% if (Boolean.TRUE.equals(session.getAttribute("adminLoggedIn"))) { %>
                        <span>Admin access</span>
                        <form action="LogoutServlet" method="POST">
                            <button type="submit" class="admin-button">Logout</button>
                        </form>
                    <% } else { %>
                        <a href="adminLogin.jsp" class="admin-button">Admin Login</a>
                    <% } %>
                </div>
                <!-- application information -->
                <section class="dashboard-information">
                    <h3>About This Application</h3>
                    <p>
                        This application allows students to manage and present their personal information in an 
                        organized and user-friendly format.
                    </p>                   
                </section>                
            </main>        
        </div>            
    </body>
</html>
