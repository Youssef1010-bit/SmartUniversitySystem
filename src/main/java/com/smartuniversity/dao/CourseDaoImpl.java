
package com.smartuniversity.dao;

import com.smartuniversity.database.DBConnection;
import com.smartuniversity.model.Course;
import com.smartuniversity.model.StudentCourse;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDaoImpl implements CourseDao {

    @Override
    public boolean registerCourse(int studentId, int courseId) {
        String sql = "{call dbo.sp_RegisterCourse(?, ?)}";

        try (Connection connection = DBConnection.getConnection();
             CallableStatement statement = connection.prepareCall(sql)) {

            statement.setInt(1, studentId);
            statement.setInt(2, courseId);
            statement.execute();
            return true;

        } catch (SQLException e) {
            System.out.println("Course Registration Failed!");
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public boolean dropCourse(int studentId, int courseId) {
        String sql = "{call dbo.sp_DropCourse(?, ?)}";

        try (Connection connection = DBConnection.getConnection();
             CallableStatement statement = connection.prepareCall(sql)) {

            statement.setInt(1, studentId);
            statement.setInt(2, courseId);
            statement.execute();
            return true;

        } catch (SQLException e) {
            System.out.println("Course Drop Failed!");
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public List<Course> getAvailableCourses() {
        List<Course> courses = new ArrayList<>();

        String sql = """
                SELECT course_id, course_name, description,
                       capacity, instructor_id, schedule
                FROM CourseDetails
                WHERE available_seats > 0
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                int instructorValue = result.getInt("instructor_id");
                Integer instructorId =
                        result.wasNull() ? null : instructorValue;

                Course course = new Course(
                        result.getInt("course_id"),
                        result.getString("course_name"),
                        result.getString("description"),
                        result.getInt("capacity"),
                        instructorId,
                        result.getString("schedule")
                );

                courses.add(course);
            }

        } catch (SQLException e) {
            System.out.println("Getting Available Courses Failed!");
            System.out.println(e.getMessage());
        }

        return courses;
    }

    @Override
    public List<StudentCourse> getStudentCourses(int studentId) {
        List<StudentCourse> courses = new ArrayList<>();

        String sql = """
                SELECT
                    e.enrollment_id,
                    sr.student_id,
                    sr.course_id,
                    sr.course_name,
                    c.description,
                    i_user.full_name AS instructor_name,
                    c.schedule,
                    sr.enrollment_date,
                    sr.status,
                    sr.grade,
                    sr.remarks
                FROM StudentResults sr
                JOIN Enrollments e
                    ON sr.student_id = e.student_id
                    AND sr.course_id = e.course_id
                JOIN Courses c
                    ON sr.course_id = c.course_id
                LEFT JOIN Instructors i
                    ON c.instructor_id = i.instructor_id
                LEFT JOIN Users i_user
                    ON i.user_id = i_user.user_id
                WHERE sr.student_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, studentId);

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    Date date = result.getDate("enrollment_date");

                    StudentCourse course = new StudentCourse(
                            result.getInt("enrollment_id"),
                            result.getInt("student_id"),
                            result.getInt("course_id"),
                            result.getString("course_name"),
                            result.getString("description"),
                            result.getString("instructor_name"),
                            result.getString("schedule"),
                            date == null ? null : date.toLocalDate(),
                            result.getString("status"),
                            result.getBigDecimal("grade"),
                            result.getString("remarks")
                    );

                    courses.add(course);
                }
            }

        } catch (SQLException e) {
            System.out.println("Getting Student Courses Failed!");
            System.out.println(e.getMessage());
        }

        return courses;
    }

    // Add a new course
    @Override
    public boolean addCourse(Course course) {

        String sql = """
                INSERT INTO Courses
                (course_name, description, capacity, instructor_id, schedule)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, course.getName());
            statement.setString(2, course.getDescription());
            statement.setInt(3, course.getCapacity());

            if (course.getInstructorId() == null) {
                statement.setNull(4, Types.INTEGER);
            } else {
                statement.setInt(4, course.getInstructorId());
            }

            statement.setString(5, course.getSchedule());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Adding Course Failed!");
            System.out.println(e.getMessage());
            return false;
        }
    }

    // Update course information
    @Override
    public boolean updateCourse(Course course) {

        String sql = """
                UPDATE Courses
                SET course_name = ?,
                    description = ?,
                    capacity = ?,
                    instructor_id = ?,
                    schedule = ?
                WHERE course_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, course.getName());
            statement.setString(2, course.getDescription());
            statement.setInt(3, course.getCapacity());

            if (course.getInstructorId() == null) {
                statement.setNull(4, Types.INTEGER);
            } else {
                statement.setInt(4, course.getInstructorId());
            }

            statement.setString(5, course.getSchedule());
            statement.setInt(6, course.getCourseId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Updating Course Failed!");
            System.out.println(e.getMessage());
            return false;
        }
    }

    // Delete a course
    @Override
    public boolean deleteCourse(int courseId) {

        String sql = """
                DELETE FROM Courses
                WHERE course_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, courseId);
            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Deleting Course Failed!");
            System.out.println(e.getMessage());
            return false;
        }
    }

    // Assign or remove an instructor
    @Override
    public boolean assignInstructor(int courseId, Integer instructorId) {

        String sql = """
                UPDATE Courses
                SET instructor_id = ?
                WHERE course_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            if (instructorId == null) {
                statement.setNull(1, Types.INTEGER);
            } else {
                statement.setInt(1, instructorId);
            }

            statement.setInt(2, courseId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Assigning Instructor Failed!");
            System.out.println(e.getMessage());
            return false;
        }
    }
}
