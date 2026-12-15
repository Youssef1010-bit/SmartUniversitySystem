package com.smartuniversity.model;

public class Instructor extends User{
    private int instructorId;
    private String department;
    public Instructor(int userId, String username, String passwordHash,
                      String fullName, String email,
                      int instructorId, String department) {

        super(userId, username, passwordHash, fullName, email, "INSTRUCTOR");

        this.instructorId = instructorId;
        this.department = department;
    }

    public int getInstructorId() {
        return instructorId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
