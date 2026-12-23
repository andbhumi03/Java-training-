
package com.academy.dao;

import com.academy.model.Student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentDAO {

    public boolean registerStudent(Student student) throws SQLException {

        String query = "INSERT INTO students (full_name, email, age, course) VALUES (?, ?, ?, ?)";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, student.getFullName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getCourse());

            int rows = ps.executeUpdate();

            return rows > 0;
        }

    }
    public java.util.List<Student> getAllStudents() throws SQLException {

        java.util.List<Student> students = new java.util.ArrayList<>();

        String query = "SELECT * FROM students";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             java.sql.ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Student student = new Student(
                        rs.getInt("student_id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getInt("age"),
                        rs.getString("course")
                );

                students.add(student);
            }
        }

        return students;
    }
    public java.util.List<Student> searchStudents(String keyword) throws SQLException {

        java.util.List<Student> students = new java.util.ArrayList<>();

        String query = "SELECT * FROM students WHERE full_name LIKE ? OR course LIKE ?";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            String search = "%" + keyword + "%";

            ps.setString(1, search);
            ps.setString(2, search);

            try (java.sql.ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Student student = new Student(
                            rs.getInt("student_id"),
                            rs.getString("full_name"),
                            rs.getString("email"),
                            rs.getInt("age"),
                            rs.getString("course")
                    );

                    students.add(student);
                }
            }
        }

        return students;
    }
}

