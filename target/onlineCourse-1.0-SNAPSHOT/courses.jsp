<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ page import="java.util.List" %>
        <%@ page import="com.shubh.onlineCourse.model.Course" %>
            <!DOCTYPE html>
            <html>

            <head>
                <title>Courses List</title>
                <link rel="stylesheet" type="text/css" href="css/style.css">
            </head>

            <body>
                <div class="container">
                    <div class="nav">
                        <a href="index.jsp">Home</a>
                        <a href="instructors">Instructors</a>
                    </div>
                    <h1>Available Courses</h1>
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Title</th>
                                <th>Category</th>
                                <th>Instructor</th>
                                <th>Price</th>
                                <th>Duration</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% List<Course> listCourse = (List<Course>) request.getAttribute("listCourse");
                                    if (listCourse != null) {
                                    for (Course course : listCourse) {
                                    %>
                                    <tr>
                                        <td>
                                            <%= course.getCourseId() %>
                                        </td>
                                        <td>
                                            <%= course.getTitle() %>
                                        </td>
                                        <td>
                                            <%= course.getCategory() %>
                                        </td>
                                        <td>
                                            <%= course.getInstructorName() !=null ? course.getInstructorName() : "N/A"
                                                %>
                                        </td>
                                        <td>
                                            <%= course.getPrice() %>
                                        </td>
                                        <td>
                                            <%= course.getDuration() %>
                                        </td>
                                    </tr>
                                    <% } } else { %>
                                        <tr>
                                            <td colspan="6">No courses found.</td>
                                        </tr>
                                        <% } %>
                        </tbody>
                    </table>
                </div>
            </body>

            </html>