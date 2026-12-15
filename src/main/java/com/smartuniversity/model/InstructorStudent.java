
package com.smartuniversity.model;

import java.time.LocalDate;

public class InstructorStudent {

    private int instructorId;
    private int courseId;
    private String courseName;
    private int studentId;
    private String studentName;
    private String studentEmail;
    private LocalDate enrollmentDate;

    public InstructorStudent(int instructorId, int courseId,
                             String courseName, int studentId,
                             String studentName, String studentEmail,
                             LocalDate enrollmentDate) {

        this.instructorId = instructorId;
        this.courseId = courseId;
        this.courseName = courseName;
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.enrollmentDate = enrollmentDate;
    }

    public int getInstructorId() { return instructorId; }
    public int getCourseId() { return courseId; }
    public String getCourseName() { return courseName; }
    public int getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public String getStudentEmail() { return studentEmail; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
}
