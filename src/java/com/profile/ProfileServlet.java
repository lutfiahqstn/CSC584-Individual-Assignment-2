/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.profile;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
@WebServlet (name = "ProfileServlet", urlPatterns = {"/ProfileServlet"})
public class ProfileServlet extends HttpServlet {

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
        
        request.setCharacterEncoding("UTF-8");
        
        //retrieve information from HTML form
        String name = request.getParameter("name").trim();
        String studentID = request.getParameter("studentID").trim();
        String programme = request.getParameter("programme").trim();
        String email = request.getParameter("email").trim();
        String hobbies = request.getParameter("hobbies").trim();
        String introduction = request.getParameter("introduction").trim();

        // create ProfileBean object
        ProfileBean profile = new ProfileBean();

        profile.setName(name);
        profile.setStudentID(studentID);
        profile.setProgramme(programme);
        profile.setEmail(email);
        profile.setHobbies(hobbies);
        profile.setIntroduction(introduction);
        
        // SQL INSERT statement
        String sql = "INSERT INTO PROFILE " + "(studentID, name, programme, email, hobbies, introduction) " + "VALUES (?, ?, ?, ?, ?, ?)";
        
        // save profile information into database
        try (Connection conn = DBConnection.getConnection(); 
            PreparedStatement pstmt = conn.prepareStatement(sql))
        {
            pstmt.setString(1, profile.getStudentID());
            pstmt.setString(2, profile.getName());
            pstmt.setString(3, profile.getProgramme());
            pstmt.setString(4, profile.getEmail());
            pstmt.setString(5, profile.getHobbies());
            pstmt.setString(6, profile.getIntroduction());
            
            pstmt.executeUpdate();            
        }
        catch (SQLException e)
        {
            throw new ServletException("Unable to save profile information.", e);
        }
        
        // store information in HttpSession
        HttpSession session = request.getSession();
        
        session.setAttribute("name", profile.getName());
        session.setAttribute("studentID", profile.getStudentID());
        session.setAttribute("programme", profile.getProgramme());
        session.setAttribute("email", profile.getEmail());
        session.setAttribute("hobbies", profile.getHobbies());
        session.setAttribute("introduction", profile.getIntroduction());
        
        // pass information to JSP
        request.setAttribute("name", profile.getName());
        request.setAttribute("studentID", profile.getStudentID());
        request.setAttribute("programme", profile.getProgramme());
        request.setAttribute("email", profile.getEmail());
        request.setAttribute("hobbies", profile.getHobbies());
        request.setAttribute("introduction", profile.getIntroduction());
        
        // forward to profile.jsp
        RequestDispatcher dispatcher = request.getRequestDispatcher("/profile.jsp");
        dispatcher.forward(request, response);
    }

    protected void displayProfile(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // check whether profile information exists
        if (session == null || session.getAttribute("name") == null) 
        {
            response.sendRedirect(request.getContextPath() + "/index.html");
            return;
        }

        // retrieve existing profile information
        request.setAttribute("name", session.getAttribute("name"));
        request.setAttribute("studentID", session.getAttribute("studentID"));
        request.setAttribute("programme", session.getAttribute("programme"));
        request.setAttribute("email", session.getAttribute("email"));
        request.setAttribute("hobbies", session.getAttribute("hobbies"));
        request.setAttribute("introduction", session.getAttribute("introduction"));

        // forward request to profile.jsp
        RequestDispatcher dispatcher = request.getRequestDispatcher("/profile.jsp");
        dispatcher.forward(request, response);
    }  
    
    protected void viewAllProfiles(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<ProfileBean> profiles = new ArrayList<>();
        
        String sql = "SELECT * FROM PROFILE";
        
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) 
        {
            while (rs.next()) 
            {
                ProfileBean profile = new ProfileBean();
                profile.setStudentID(rs.getString("studentID"));
                profile.setName(rs.getString("name"));
                profile.setProgramme(rs.getString("programme"));
                profile.setEmail(rs.getString("email"));
                profile.setHobbies(rs.getString("hobbies"));
                profile.setIntroduction(rs.getString("introduction"));
                profiles.add(profile);
            }           
            request.setAttribute("profiles", profiles);
            request.getRequestDispatcher("/viewProfiles.jsp").forward(request, response);
        } catch (Exception e) 
        {
            throw new ServletException("Unable to retrieve student profiles.", e);
        }
    }
    
    protected void searchProfiles(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String keyword = request.getParameter("keyword");
        
        if (keyword == null) 
        {
            keyword = "";
        }
        
        keyword = keyword.trim();
        
        List<ProfileBean> profiles = new ArrayList<>();
        
        String sql = "SELECT * FROM PROFILE " + "WHERE LOWER(studentID) LIKE LOWER(?) " + "OR LOWER(name) LIKE LOWER(?)";
        
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) 
        {
            pstmt.setString(1, "%" + keyword + "%");
            pstmt.setString(2, "%" + keyword + "%");
            
            try (ResultSet rs = pstmt.executeQuery()) 
            {
                while (rs.next()) 
                {
                    ProfileBean profile = new ProfileBean();
                    profile.setStudentID(rs.getString("studentID"));
                    profile.setName(rs.getString("name"));
                    profile.setProgramme(rs.getString("programme"));
                    profile.setEmail(rs.getString("email"));
                    profile.setHobbies(rs.getString("hobbies"));
                    profile.setIntroduction(rs.getString("introduction"));

                    profiles.add(profile);
                }
            }
            
            request.setAttribute("profiles", profiles);
            request.setAttribute("keyword", keyword);
            request.getRequestDispatcher("/viewProfiles.jsp").forward(request, response);

        } catch (SQLException e) 
        {
            throw new ServletException("Unable to search student profiles.", e);
        }
    }
    
    protected void updateStudentProfile(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession adminSession = request.getSession(false);
        if (adminSession == null || !Boolean.TRUE.equals(adminSession.getAttribute("adminLoggedIn")))
        {
            response.sendRedirect(request.getContextPath() + "/adminLogin.jsp");
            return;
        }

        
        request.setCharacterEncoding("UTF-8");
        
        String studentID = request.getParameter("studentID");
        String name = request.getParameter("name");
        String programme = request.getParameter("programme");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String introduction = request.getParameter("introduction");
        
        String sql = "UPDATE PROFILE SET name = ?, programme = ?, " + "email = ?, hobbies = ?, introduction = ? " + "WHERE studentID = ?";
        
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, name.trim());
            pstmt.setString(2, programme.trim());
            pstmt.setString(3, email.trim());
            pstmt.setString(4, hobbies.trim());
            pstmt.setString(5, introduction.trim());
            pstmt.setString(6, studentID.trim());
            
            int rowsUpdated = pstmt.executeUpdate();
            
            if (rowsUpdated == 0) 
            {
                throw new ServletException("Student profile not found.");
            }
            
            HttpSession session = request.getSession(false);
            
            if (session != null && studentID.equals(session.getAttribute("studentID"))) 
            {
                session.setAttribute("name", name.trim());
                session.setAttribute("studentID", studentID.trim());
                session.setAttribute("programme", programme.trim());
                session.setAttribute("email", email.trim());
                session.setAttribute("hobbies", hobbies.trim());
                session.setAttribute("introduction", introduction.trim());
            }
            
            response.sendRedirect(request.getContextPath() + "/ProfileServlet?action=viewAll");       
        } 
        catch (SQLException e) 
        {
            throw new ServletException("Unable to update student profile.", e);
        }
    }
    
    protected void deleteStudentProfile(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession adminSession = request.getSession(false);
        if (adminSession == null || !Boolean.TRUE.equals(adminSession.getAttribute("adminLoggedIn")))
        {
            response.sendRedirect(request.getContextPath() + "/adminLogin.jsp");
            return;
        }

        
        String studentID = request.getParameter("studentID");
        
        String sql = "DELETE FROM PROFILE WHERE studentID = ?";
        
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, studentID.trim());
            
            int rowsDeleted = pstmt.executeUpdate();
            
            if (rowsDeleted == 0) 
            {
                throw new ServletException("Student profile not found.");
            }
            
            response.sendRedirect(request.getContextPath() + "/ProfileServlet?action=viewAll");
        } 
        catch (SQLException e) 
        {
            throw new ServletException("Unable to delete student profile.", e);
        }
    }
    
    protected void editStudentProfile(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession adminSession = request.getSession(false);
        if (adminSession == null || !Boolean.TRUE.equals(adminSession.getAttribute("adminLoggedIn")))
        {
            response.sendRedirect(request.getContextPath() + "/adminLogin.jsp");
            return;
        }

        
        String studentID = request.getParameter("studentID");
        
        String sql = "SELECT * FROM PROFILE WHERE studentID = ?";
        
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, studentID);
            
            try (ResultSet rs = pstmt.executeQuery()) 
            {
                if (rs.next()) 
                {
                    request.setAttribute("studentID", rs.getString("studentID"));
                    request.setAttribute("name", rs.getString("name"));
                    request.setAttribute("programme", rs.getString("programme"));
                    request.setAttribute("email", rs.getString("email"));
                    request.setAttribute("hobbies", rs.getString("hobbies"));
                    request.setAttribute("introduction", rs.getString("introduction"));

                    request.getRequestDispatcher("/editProfile.jsp").forward(request, response);
                } 
                else 
                {
                    response.sendRedirect(request.getContextPath() + "/ProfileServlet?action=viewAll");
                }
            }
        } 
        catch (SQLException e) 
        {
            throw new ServletException("Unable to load student profile.", e);
        }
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
        
        String action = request.getParameter("action");
        
        if ("viewAll".equals(action)) 
        {
            viewAllProfiles(request, response);
        }
        else if ("search".equals(action))
        {
            searchProfiles(request, response);
        }
        else if ("edit".equals(action)) 
        {
            editStudentProfile(request, response);
        }
        else 
        {
             displayProfile(request, response);
        }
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
        request.setCharacterEncoding("UTF-8");
        
        String action = request.getParameter("action");
        
        if ("update".equals(action)) 
        {
            updateStudentProfile(request, response);
        }
        else if ("delete".equals(action)) 
        {
            deleteStudentProfile(request, response);
        }
        else 
        {
            processRequest(request, response);
        }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Personal Profile Servlet";
    }// </editor-fold>

}
