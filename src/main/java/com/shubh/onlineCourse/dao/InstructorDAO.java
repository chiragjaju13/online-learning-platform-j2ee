package com.shubh.onlineCourse.dao;

import com.shubh.onlineCourse.model.Instructor;
import com.shubh.onlineCourse.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class InstructorDAO {

    public List<Instructor> getAllInstructors() {
        List<Instructor> instructors = new ArrayList<>();
        String sql = "SELECT * FROM instructors";

        try (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Instructor instructor = new Instructor();
                instructor.setInstructorId(rs.getInt("instructor_id"));
                instructor.setName(rs.getString("name"));
                instructor.setExpertise(rs.getString("expertise"));
                instructor.setEmail(rs.getString("email"));
                instructors.add(instructor);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return instructors;
    }
}
