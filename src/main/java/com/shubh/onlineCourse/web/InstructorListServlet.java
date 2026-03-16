package com.shubh.onlineCourse.web;

import com.shubh.onlineCourse.dao.InstructorDAO;
import com.shubh.onlineCourse.model.Instructor;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/instructors")
public class InstructorListServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private InstructorDAO instructorDAO;

    public void init() {
        instructorDAO = new InstructorDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Instructor> listInstructor = instructorDAO.getAllInstructors();
        request.setAttribute("listInstructor", listInstructor);
        request.getRequestDispatcher("instructors.jsp").forward(request, response);
    }
}
