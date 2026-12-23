package com.academy.controlller;

import com.academy.dao.StudentDAO;
import com.academy.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/students")
public class StudentListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            StudentDAO dao = new StudentDAO();

            String keyword = request.getParameter("keyword");

            List<Student> students;

            if (keyword == null || keyword.trim().isEmpty()) {
                students = dao.getAllStudents();
            } else {
                students = dao.searchStudents(keyword.trim());
            }
            System.out.println("Total students fetched: " + students.size());

            request.setAttribute("students", students);

            request.getRequestDispatcher("/student-list.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            throw new ServletException(e);
        }

    }
}
