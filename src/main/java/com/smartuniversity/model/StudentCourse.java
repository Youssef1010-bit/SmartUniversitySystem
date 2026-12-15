
package com.smartuniversity.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class StudentCourse {

    private int enrollmentId;
    private int studentId;
    private int courseId;
    private String courseName;
    private String description;
    private String instructorName;
    private String schedule;
    private LocalDate enrollmentDate;
    private String status;
    private BigDecimal grade;
    private String remarks;

    public StudentCourse(int enrollmentId, int studentId, int courseId,
                         String courseName, String description,
                         String instructorName, String schedule,
                         LocalDate enrollmentDate, String status,
                         BigDecimal grade, String remarks) {

        this.enrollmentId = enrollmentId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.courseName = courseName;
        this.description = description;
        this.instructorName = instructorName;
        this.schedule = schedule;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
        this.grade = grade;
        this.remarks = remarks;
    }

    public int getEnrollmentId() {
        return enrollmentId;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getDescription() {
        return description;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public String getSchedule() {
        return schedule;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public String getStatus() {
        return status;
    }

    public BigDecimal getGrade() {
        return grade;
    }

    public String getRemarks() {
        return remarks;
    }
}
