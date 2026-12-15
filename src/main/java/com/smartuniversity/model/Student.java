package com.smartuniversity.model;

public class Student extends User{

    private int studentId;
    private String department;
    private int academicYear;

    public Student(int userId, String username, String passwordHash,
                   String fullName, String email,
                   int studentId, String department, int academicYear) {

        super(userId, username, passwordHash, fullName, email, "STUDENT");

        this.studentId = studentId;
        this.department = department;
        this.academicYear = academicYear;
    }
    public int getStudentId() {
        return studentId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getAcademicYear() {
        return academicYear;
    }

    public void setAcademicYear(int academicYear) {
        this.academicYear = academicYear;
    }

}
