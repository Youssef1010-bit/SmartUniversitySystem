package com.smartuniversity.model;

    import java.time.LocalDate;

    public class Enrollment {

        private int enrollmentId;
        private int studentId;
        private int courseId;
        private LocalDate enrollmentDate;
        private String status;

        public Enrollment(int enrollmentId, int studentId, int courseId,
                          LocalDate enrollmentDate, String status) {

            this.enrollmentId = enrollmentId;
            this.studentId = studentId;
            this.courseId = courseId;
            this.enrollmentDate = enrollmentDate;
            this.status = status;
        }

        public int getEnrollmentId() {
            return enrollmentId;
        }

        public int getStudentId() {
            return studentId;
        }

        public void setStudentId(int studentId) {
            this.studentId = studentId;
        }

        public int getCourseId() {
            return courseId;
        }

        public void setCourseId(int courseId) {
            this.courseId = courseId;
        }

        public LocalDate getEnrollmentDate() {
            return enrollmentDate;
        }

        public void setEnrollmentDate(LocalDate enrollmentDate) {
            this.enrollmentDate = enrollmentDate;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

    }
