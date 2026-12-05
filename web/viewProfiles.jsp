<%--
    Author     : User
--%>

<%@page import="java.util.List"%>
<%@page import="com.profile.ProfileBean"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    boolean isAdmin = Boolean.TRUE.equals(session.getAttribute("adminLoggedIn"));
    List<ProfileBean> profiles = (List<ProfileBean>) request.getAttribute("profiles");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>All Student Profiles</title>
        <link rel="stylesheet" href="css/style.css">
        
        <style>
            /* main page */
            body 
            {
                background: #F1F5F9;
                font-family: 'Poppins', sans-serif;
            }
            
            .container 
            {
                width: 94%;
                max-width: 1050px;
                margin: 25px auto;
                padding: 24px;
                box-sizing: border-box;
                background: #FFFFFF;
                border-radius: 15px;
                box-shadow: 0 5px 20px rgba(0,0,0,0.08);
            }
            
            /* header */
            .form-header 
            {
                background: #15365B;
                color: white;
                padding: 25px 15px;
                text-align: center;
                border-radius: 10px;
                margin-bottom: 20px;
            }
            
            .form-header h1 
            {
                font-size: 28px;
                margin-bottom: 8px;
            }
            
            .form-header p 
            {
                font-size: 14px;
                color: #DBEAFE;
            }
            
            /* search section */
            .search-container 
            {
                width: 90%;
                max-width: 620px;
                margin: 14px auto 22px;
            }
            
            .search-form 
            {
                display: flex;
                align-items: center;
                gap: 8px;
                margin-bottom: 0;
            }
            
            .search-input 
            {
                flex: 1;
                width: auto;
                min-width: 0;
                height: 42px;
                padding: 0 13px;
                border: 1px solid #CBD5E1;
                border-radius: 8px;
                font-size: 13px;
                outline: none;
                box-sizing: border-box;
            }
            
            .search-input:focus 
            {
                border-color: #2563EB;
                box-shadow: 0 0 0 3px rgba(37,99,235,0.12);
            }
            
            .search-btn 
            {
                height: 42px;
                padding: 0 17px;
                background: #2563EB;
                color: white;
                border: none;
                border-radius: 8px;
                font-size: 13px;
                font-weight: 600;
                cursor: pointer;
                white-space: nowrap;
            }
            
            .search-btn:hover 
            {
                background: #1D4ED8;
            }
            
            .view-all-btn 
            {
                height: 42px;
                padding: 0 14px;
                display: inline-flex;
                align-items: center;
                justify-content: center;
                background: #E8EFF8;
                color: #15365B;
                border-radius: 8px;
                text-decoration: none;
                font-size: 12px;
                font-weight: 600;
                white-space: nowrap;
            }
            
            .view-all-btn:hover 
            {
                background: #D2E1F3;
            }
            
            /* student profile list */
            .student-list 
            {
                width: 88%;
                max-width: 680px;
                margin: 0 auto;
                display: flex;
                flex-direction: column;
                gap: 16px;
            }
            
            /* individual student card */
            .student-card 
            {
                width: 100%;
                box-sizing: border-box;
                padding: 18px 20px;
                border: 1px solid #E2E8F0;
                border-radius: 11px;
                background: #FFFFFF;
                transition: 0.2s;
            }
            
            .student-card:hover 
            {
                border-color: #93C5FD;
                box-shadow: 0 4px 12px rgba(37,99,235,0.08);
            }
            
            /* student header */
            .student-card-header 
            {
                display: flex;
                justify-content: space-between;
                align-items: center;
                gap: 12px;
                margin-bottom: 16px;
            }
            
            .student-card-header h2 
            {
                font-size: 16px;
                color: #15365B;
                margin: 0 0 7px;
            }
            
            .student-id 
            {
                color: #64748B;
                font-size: 12px;
            }
            
            .student-badge 
            {
                background: #DBEAFE;
                color: #1D4ED8;
                padding: 6px 12px;
                border-radius: 20px;
                font-size: 11px;
                font-weight: bold;
                white-space: nowrap;
            }
            
            /* student information */
            .student-details 
            {
                display: grid;
                grid-template-columns: 1fr 1fr;
                gap: 15px 20px;
                padding-top: 14px;
                border-top: 1px solid #E2E8F0;
            }
            
            .detail-item label 
            {
                display: block;
                color: #64748B;
                font-size: 10px;
                font-weight: bold;
                text-transform: uppercase;
                margin-bottom: 6px;
            }
            
            .detail-item 
            {
                min-width: 0;
            }
            
            .detail-item p 
            {
                color: #334155;
                font-size: 13px;
                line-height: 1.5;
                margin: 0;
                overflow-wrap: anywhere;
            }
            
            /* empty records */
            .empty-message 
            {
                text-align: center;
                padding: 30px 15px;
                background: #F8FAFC;
                border-radius: 10px;
                color: #64748B;
            }
            
            /* back button */
            .button-group 
            {
                display: flex;
                justify-content: center;
                margin-top: 22px;
            }
            
            .back-btn 
            {
                display: inline-block;
                padding: 11px 25px;
                background: #2563EB;
                color: white;
                text-decoration: none;
                border-radius: 8px;
                font-size: 13px;
                font-weight: 600;
                transition: 0.2s;
            }
            
            .back-btn:hover 
            {
                background: #1D4ED8;
            }
            
            /* mobile responsive */
            @media (max-width: 650px) 
            {
                .container 
                {
                    width: 96%;
                    padding: 14px;
                }
                
                .form-header h1 
                {
                    font-size: 21px;
                }
                
                .search-container 
                {
                    width: 100%;
                }
                
                .search-form 
                {
                    flex-wrap: wrap;
                }
                
                .search-input 
                {
                    flex-basis: 100%;
                }
                
                .search-btn, .view-all-btn 
                {
                    flex: 1;
                    text-align: center;
                }
                
                .student-list 
                {
                    width: 100%;
                }
                
                .student-card 
                {
                    padding: 15px;
                }
                
                .student-details 
                {
                    grid-template-columns: 1fr;
                    gap: 13px;
                }
                
                .student-card-header h2 
                {
                    font-size: 14px;
                }
            }
            
            .profile-actions 
            {
                display: flex;
                justify-content: flex-end;
                align-items: center;
                gap: 10px;
                margin-top: 18px;
                padding-top: 14px;
                border-top: 1px solid #E2E8F0;
            }
            
            .profile-actions form 
            {
                margin: 0;
            }
            
            .update-btn, .delete-btn 
            {
                display: inline-flex;
                align-items: center;
                justify-content: center;
                padding: 9px 16px;
                border: none;
                border-radius: 7px;
                font-family: inherit;
                font-size: 12px;
                font-weight: 600;
                text-decoration: none;
                cursor: pointer;
            }

            .update-btn 
            {
                background: #2563EB;
                color: white;
            }
            
            .delete-btn 
            {
                background: #FEE2E2;
                color: #B91C1C;
            }
            
            .update-btn:hover 
            {
                background: #1D4ED8;
            }
            
            .delete-btn:hover 
            {
                background: #FECACA;
            }
        </style>
    </head>
    <body>
        <!-- main display container -->
        <div class="container">
            <div class="form-header">
                <h1>ALL STUDENT PROFILES</h1>
                <p>View registered student information</p>
            </div>
            <div class="admin-navigation">
                <% if (isAdmin) { %>
                    <span>Admin access</span>
                    <form action="LogoutServlet" method="POST">
                        <button type="submit" class="admin-button">Logout</button>
                    </form>
                <% } else { %>
                    <a href="adminLogin.jsp" class="admin-button">Admin Login</a>
                <% } %>
            </div>
            <!-- search student profiles -->
            <div class="search-container">
                <form action="ProfileServlet" method="GET" class="search-form">
                    <input type="hidden" name="action" value="search">
                    <input type="text" name="keyword" class="search-input" placeholder="Search by Student ID or Name" value="<%= escapeHtml(request.getAttribute("keyword")) %>" required>
                    <button type="submit" class="search-btn">
                        Search                       
                    </button>
                    
                    <a href="ProfileServlet?action=viewAll" class="view-all-btn">
                        View All Profiles
                    </a>
                </form>
            </div>
            <!-- student profile cards -->
            <div class="student-list">
                <% if (profiles != null && !profiles.isEmpty()) 
                {
                    for (ProfileBean profile : profiles) 
                    {
                %>
                <div class="student-card">
                    <div class="student-card-header">
                        <div>
                            <h2><%= escapeHtml(profile.getName()) %></h2>
                            <span class="student-id">
                                ID: <%= escapeHtml(profile.getStudentID()) %>
                            </span>
                        </div>
                            <span class="student-badge">Student</span>
                    </div>
                    <div class="student-details">
                        <div class="detail-item">
                            <label>Programme</label>
                            <p><%= escapeHtml(profile.getProgramme()) %></p>
                        </div>
                        <div class="detail-item">
                            <label>Email Address</label>
                            <p><%= escapeHtml(profile.getEmail()) %></p>
                        </div>
                        <div class="detail-item">
                            <label>Hobbies</label>
                            <p><%= escapeHtml(profile.getHobbies()) %></p>
                        </div>
                        <div class="detail-item">
                            <label>Introduction</label>
                            <p><%= escapeHtml(profile.getIntroduction()) %></p>
                        </div>
                    </div>
                    <!-- student profile actions -->
                    <% if (isAdmin) { %>
                    <div class="profile-actions">
                        <a href="<%= request.getContextPath() %>/ProfileServlet?action=edit&studentID=<%= java.net.URLEncoder.encode(profile.getStudentID(), "UTF-8") %>" class="update-btn">
                            Update Profile
                        </a>
                        <form action="ProfileServlet" method="POST" onsubmit="return confirm('Are you sure you want to delete this student profile?');">
                            <input type="hidden" name="action" value="delete">
                            <input type="hidden" name="studentID" value="<%= escapeHtml(profile.getStudentID()) %>">
                            <button type="submit" class="delete-btn">
                                Delete Profile
                            </button>
                        </form>
                    </div>
                    <% } %>
                </div>
                <%  
                    }
                } 
                else 
                { %>                
                    <div class="empty-message">
                        <h3>No Student Profiles Found</h3>
                        <p>Try another Student ID or Name.</p>
                    </div>
                <% } 
                %>
            </div>   
            <div class="button-group">
                <a href="dashboard.jsp" class="back-btn">
                    Back to Dashboard
                </a>
            </div>
        </div>
    </body>
</html>

<%!
    // method to escape HTML characters
    private String escapeHtml(Object value) {

        if (value == null) {
            return "";
        }

        String text = value.toString();

        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;")
                   .replace("'", "&#39;");
    }
%>

