package com.smartuniversity.model;

import java.math.BigDecimal;

public class Grade {

    private int gradeId;
    private int enrollmentId;
    private BigDecimal grade;
    private String remarks;

    public Grade(int gradeId, int enrollmentId,
                 BigDecimal grade, String remarks) {

        this.gradeId = gradeId;
        this.enrollmentId = enrollmentId;
        this.grade = grade;
        this.remarks = remarks;
    }

    public int getGradeId() {
        return gradeId;
    }

    public int getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(int enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public BigDecimal getGrade() {
        return grade;
    }

    public void setGrade(BigDecimal grade) {
        this.grade = grade;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }


}