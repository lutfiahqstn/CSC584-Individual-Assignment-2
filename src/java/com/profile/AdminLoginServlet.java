package com.profile;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "AdminLoginServlet", urlPatterns = {"/AdminLoginServlet"})
public class AdminLoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String adminUsername = getServletContext().getInitParameter("adminUsername");
        String adminPassword = getServletContext().getInitParameter("adminPassword");

        if (adminUsername != null && adminPassword != null
                && adminUsername.equals(username) && adminPassword.equals(password))
        {
            HttpSession session = request.getSession();
            request.changeSessionId();
            session.setAttribute("adminLoggedIn", true);
            response.sendRedirect(request.getContextPath() + "/ProfileServlet?action=viewAll");
        }
        else
        {
            request.setAttribute("error", "Invalid username or password.");
            request.getRequestDispatcher("/adminLogin.jsp").forward(request, response);
        }
    }
}
