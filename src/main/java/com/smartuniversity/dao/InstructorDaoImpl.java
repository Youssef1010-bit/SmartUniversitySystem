
package com.smartuniversity.dao;

import com.smartuniversity.database.DBConnection;
import com.smartuniversity.model.Course;
import com.smartuniversity.model.InstructorStudent;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class InstructorDaoImpl implements InstructorDao {

    @Override
    public List<Course> getInstructorCourses(int instructorId) {

        List<Course> courses = new ArrayList<>();

        String sql = """
                SELECT course_id, course_name, description,
                       capacity, instructor_id, schedule
                FROM Courses
                WHERE instructor_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, instructorId);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    Course course = new Course(
                            result.getInt("course_id"),
                            result.getString("course_name"),
                            result.getString("description"),
                            result.getInt("capacity"),
                            result.getInt("instructor_id"),
                            result.getString("schedule")
                    );

                    courses.add(course);
                }
            }

        } catch (SQLException e) {
            System.out.println("Getting Instructor Courses Failed!");
            System.out.println(e.getMessage());
        }

        return courses;
    }

    @Override
    public List<InstructorStudent> getStudentsInCourse(
            int instructorId, int courseId) {

        List<InstructorStudent> students = new ArrayList<>();

        String sql = """
                SELECT instructor_id, course_id, course_name,
                       student_id, student_name, student_email,
                       enrollment_date
                FROM InstructorClassLists
                WHERE instructor_id = ?
                  AND course_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, instructorId);
            statement.setInt(2, courseId);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    Date date = result.getDate("enrollment_date");

                    InstructorStudent student = new InstructorStudent(
                            result.getInt("instructor_id"),
                            result.getInt("course_id"),
                            result.getString("course_name"),
                            result.getInt("student_id"),
                            result.getString("student_name"),
                            result.getString("student_email"),
                            date == null ? null : date.toLocalDate()
                    );

                    students.add(student);
                }
            }

        } catch (SQLException e) {
            System.out.println("Getting Class List Failed!");
            System.out.println(e.getMessage());
        }

        return students;
    }

    @Override
    public boolean isInstructorAssignedToEnrollment(
            int instructorId, int enrollmentId) {

        String sql = """
                SELECT COUNT(*)
                FROM Enrollments e
                JOIN Courses c ON e.course_id = c.course_id
                WHERE e.enrollment_id = ?
                  AND c.instructor_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, enrollmentId);
            statement.setInt(2, instructorId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return result.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {
            System.out.println("Checking Instructor Assignment Failed!");
            System.out.println(e.getMessage());
        }

        return false;
    }
}
