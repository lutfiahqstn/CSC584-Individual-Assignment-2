    # Personal Profile Management System

Student Name: Lutfiah Qistina binti Abdol Adi

Student ID: 2026124499

**Project Description**

PersonalProfile is a web application developed to simplify the management of student personal information. It provides a centralized platform where students can register their details and access their profiles through a user-friendly dashboard.

The application allows users to view individual profiles as well as browse records of other registered students. It also includes profile searching and editing functions, giving users an easier way to locate and maintain student information. Additionally, administrators or authorized users can remove selected profile records when necessary.

The system aims to make student information management more organized, convenient and accessible.

The application integrates HTML Forms, Java Servlet, JavaBean, JDBC, JSP and Apache Derby Database to store, retrieve, update, search and delete student profile information.

**List of Implemented Features**

1. Register New Profile – Allows students to submit their personal information.

2. Personal Profile Dashboard – Provides a central navigation page where users can access the main features of the application.

3. My Profile – Displays the current user's personal information.

4. Admin Login and Logout – Admin must log in before updating or deleting profiles.

5. All Student Profiles – Displays all registered student records.

6. Search Profile – Searches student records by Student ID or name.

7. Update Student Profile – Allows the logged-in admin to update existing student records.

8. Delete Student Profile – Allows the logged-in admin to delete selected records with confirmation.

9. Responsive User Interface – Provides an organised and user-friendly interface.

**Admin Login (Assignment Demo)**

- Username: `admin`
- Password: `admin123`
- Change these demonstration credentials in `web/WEB-INF/web.xml` before using a shared deployment.
- Students can register, view My Profile, browse all profiles and search without logging in.
- Admin Login opens All Student Profiles with Update and Delete actions. Logout removes admin access and keeps the student profile session.
- Direct edit, update and delete requests also require an admin session.
