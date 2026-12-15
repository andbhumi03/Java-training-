
package com.academy.controlller;

import com.academy.dao.StudentDAO;
import com.academy.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class StudentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        int age = Integer.parseInt(request.getParameter("age"));
        String course = request.getParameter("course");

        Student student = new Student(fullName, email, age, course);

        StudentDAO dao = new StudentDAO();

        try {
            boolean result = dao.registerStudent(student);

            if (result) {
                response.sendRedirect("students");
            } else {
                response.getWriter().println("Registration failed!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: Registration failed!");
        }
    }
}
