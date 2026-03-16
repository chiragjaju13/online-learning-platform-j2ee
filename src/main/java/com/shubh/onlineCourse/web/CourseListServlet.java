package com.shubh.onlineCourse.web;

import com.shubh.onlineCourse.dao.CourseDAO;
import com.shubh.onlineCourse.model.Course;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/courses")
public class CourseListServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private CourseDAO courseDAO;

    public void init() {
        courseDAO = new CourseDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Course> listCourse = courseDAO.getAllCourses();
        request.setAttribute("listCourse", listCourse);
        request.getRequestDispatcher("courses.jsp").forward(request, response);
    }
}
