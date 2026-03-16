<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ page import="java.util.List" %>
        <%@ page import="com.shubh.onlineCourse.model.Instructor" %>
            <!DOCTYPE html>
            <html>

            <head>
                <title>Instructors List</title>
                <link rel="stylesheet" type="text/css" href="css/style.css">
            </head>

            <body>
                <div class="container">
                    <div class="nav">
                        <a href="index.jsp">Home</a>
                        <a href="courses">Courses</a>
                    </div>
                    <h1>Our Expert Instructors</h1>
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Name</th>
                                <th>Expertise</th>
                                <th>Email</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% List<Instructor> listInstructor = (List<Instructor>)
                                    request.getAttribute("listInstructor");
                                    if (listInstructor != null) {
                                    for (Instructor instructor : listInstructor) {
                                    %>
                                    <tr>
                                        <td>
                                            <%= instructor.getInstructorId() %>
                                        </td>
                                        <td>
                                            <%= instructor.getName() %>
                                        </td>
                                        <td>
                                            <%= instructor.getExpertise() %>
                                        </td>
                                        <td>
                                            <%= instructor.getEmail() %>
                                        </td>
                                    </tr>
                                    <% } } else { %>
                                        <tr>
                                            <td colspan="4">No instructors found.</td>
                                        </tr>
                                        <% } %>
                        </tbody>
                    </table>
                </div>
            </body>

            </html>