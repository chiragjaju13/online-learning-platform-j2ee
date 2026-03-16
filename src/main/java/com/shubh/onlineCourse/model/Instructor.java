package com.shubh.onlineCourse.model;

public class Instructor {
    private int instructorId;
    private String name;
    private String expertise;
    private String email;

    public Instructor() {
    }

    public Instructor(int instructorId, String name, String expertise, String email) {
        this.instructorId = instructorId;
        this.name = name;
        this.expertise = expertise;
        this.email = email;
    }

    public int getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(int instructorId) {
        this.instructorId = instructorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getExpertise() {
        return expertise;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Instructor{" +
                "instructorId=" + instructorId +
                ", name='" + name + '\'' +
                ", expertise='" + expertise + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
