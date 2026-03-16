package com.shubh.onlineCourse.dao;

import com.shubh.onlineCourse.model.Course;
import com.shubh.onlineCourse.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {

    public List<Course> getAllCourses() {
        List<Course> courses = new ArrayList<>();
        // Joining with instructors to get the instructor name as per requirement
        String sql = "SELECT c.course_id, c.title, c.category, c.price, c.duration, c.instructor_id, i.name as instructor_name "
                +
                "FROM courses c " +
                "LEFT JOIN instructors i ON c.instructor_id = i.instructor_id";

        try (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Course course = new Course();
                course.setCourseId(rs.getInt("course_id"));
                course.setTitle(rs.getString("title"));
                course.setCategory(rs.getString("category"));
                course.setPrice(rs.getBigDecimal("price"));
                course.setDuration(rs.getString("duration"));
                course.setInstructorId(rs.getInt("instructor_id"));
                course.setInstructorName(rs.getString("instructor_name")); // Setting transient field
                courses.add(course);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return courses;
    }
}
