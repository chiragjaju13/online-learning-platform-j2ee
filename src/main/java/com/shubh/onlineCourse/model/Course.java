package com.shubh.onlineCourse.model;

import java.math.BigDecimal;

public class Course {
    private int courseId;
    private String title;
    private String category;
    private int instructorId;
    private BigDecimal price;
    private String duration;

    // Optional: Full Instructor object for easier display if doing complex joins,
    // but for this simple app, we can just keep instructorId or fetch separately.
    // For the list view requirement ("instructor" name), we might want to store the
    // join result or just the ID.
    // Let's add an instructorName field for transient display purposes if needed,
    // or we just handle it in the DAO query.
    private String instructorName;

    public Course() {
    }

    public Course(int courseId, String title, String category, int instructorId, BigDecimal price, String duration) {
        this.courseId = courseId;
        this.title = title;
        this.category = category;
        this.instructorId = instructorId;
        this.price = price;
        this.duration = duration;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(int instructorId) {
        this.instructorId = instructorId;
        this.instructorId = instructorId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }

    @Override
    public String toString() {
        return "Course{" +
                "courseId=" + courseId +
                ", title='" + title + '\'' +
                ", category='" + category + '\'' +
                ", instructorId=" + instructorId +
                ", price=" + price +
                ", duration='" + duration + '\'' +
                '}';
    }
}
