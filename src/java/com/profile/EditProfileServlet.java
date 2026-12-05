/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.profile;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author User
 */
@WebServlet(name = "EditProfileServlet", urlPatterns = {"/EditProfileServlet"})
public class EditProfileServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        HttpSession session = request.getSession(false);
        if (session == null || !Boolean.TRUE.equals(session.getAttribute("adminLoggedIn")))
        {
            response.sendRedirect(request.getContextPath() + "/adminLogin.jsp");
            return;
        }


        if (session == null || session.getAttribute("studentID") == null) 
        {
            response.sendRedirect(request.getContextPath() + "/index.html");
            return;
        }
        
        String studentID = session.getAttribute("studentID").toString();
        String sql = "SELECT * FROM PROFILE WHERE studentID = ?";
        
        try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) 
        {
            pstmt.setString(1, studentID);
            
            try (ResultSet rs = pstmt.executeQuery()) 
            {
                if (rs.next()) 
                {
                    request.setAttribute("name", rs.getString("name"));
                    request.setAttribute("studentID", rs.getString("studentID"));
                    request.setAttribute("programme", rs.getString("programme"));
                    request.setAttribute("email", rs.getString("email"));
                    request.setAttribute("hobbies", rs.getString("hobbies"));
                    request.setAttribute("introduction", rs.getString("introduction"));
                    
                    RequestDispatcher dispatcher = request.getRequestDispatcher("/editProfile.jsp");
                    dispatcher.forward(request, response);
                }
                else 
                {
                response.sendError(HttpServletResponse.SC_NOT_FOUND,"Student profile not found.");                
                }
            }            
        }
        catch (SQLException e) 
        {
            throw new ServletException("Unable to retrieve profile.", e);
        }
    }
    
    protected void updateProfile(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);
        if (session == null || !Boolean.TRUE.equals(session.getAttribute("adminLoggedIn")))
        {
            response.sendRedirect(request.getContextPath() + "/adminLogin.jsp");
            return;
        }


        if (session == null || session.getAttribute("studentID") == null) 
        {
            response.sendRedirect(request.getContextPath() + "/index.html");
            return;
        }

        // retrieve updated information
        String originalStudentID = request.getParameter("originalStudentID");
        String studentID = request.getParameter("studentID");
        String name = request.getParameter("name");
        String programme = request.getParameter("programme");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String introduction = request.getParameter("introduction");

        // check for missing form values
        if (originalStudentID == null || studentID == null || name == null || programme == null || email == null ||
                hobbies == null || introduction == null) 
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Please complete all profile information.");
            return;
        }
        
        originalStudentID = originalStudentID.trim();
        studentID = studentID.trim();
        name = name.trim();
        programme = programme.trim();
        email = email.trim();
        hobbies = hobbies.trim();
        introduction = introduction.trim();
        
        String sql = "UPDATE PROFILE SET studentID = ?, name = ?, " + "programme = ?, email = ?, hobbies = ?, introduction = ? " + "WHERE studentID = ?";
        
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) 
        {
            pstmt.setString(1, studentID);
            pstmt.setString(2, name);
            pstmt.setString(3, programme);
            pstmt.setString(4, email);
            pstmt.setString(5, hobbies);
            pstmt.setString(6, introduction);
            pstmt.setString(7, originalStudentID);

            int rowsUpdated = pstmt.executeUpdate();
            
            if (rowsUpdated == 0) 
            {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Student profile not found.");
                return;
            }
        }
        catch (SQLException e) 
        {
            throw new ServletException("Unable to update profile.", e);
        }
        
        // update HttpSession after successful database update
        session.setAttribute("studentID", studentID);
        session.setAttribute("name", name);
        session.setAttribute("programme", programme);
        session.setAttribute("email", email);
        session.setAttribute("hobbies", hobbies);
        session.setAttribute("introduction", introduction);

        // pass updated information to profile.jsp
        request.setAttribute("studentID", studentID);
        request.setAttribute("name", name);
        request.setAttribute("programme", programme);
        request.setAttribute("email", email);
        request.setAttribute("hobbies", hobbies);
        request.setAttribute("introduction", introduction);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/profile.jsp");
        dispatcher.forward(request, response);
    }


    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        updateProfile(request, response);   
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Edit Personal Profile Servlet";
    }// </editor-fold>

}
