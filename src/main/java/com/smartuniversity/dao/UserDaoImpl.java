
package com.smartuniversity.dao;

import com.smartuniversity.database.DBConnection;
import com.smartuniversity.model.*;

import java.sql.*;

public class UserDaoImpl implements UserDao {

    @Override
    public User findByUsername(String username) {

        String sql = """
                SELECT
                    u.user_id,
                    u.username,
                    u.password_hash,
                    u.full_name,
                    u.email,
                    u.role,
                    s.student_id,
                    s.department AS student_department,
                    s.academic_year,
                    i.instructor_id,
                    i.department AS instructor_department
                FROM Users u
                LEFT JOIN Students s ON u.user_id = s.user_id
                LEFT JOIN Instructors i ON u.user_id = i.user_id
                WHERE u.username = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    int userId = result.getInt("user_id");
                    String userName = result.getString("username");
                    String passwordHash = result.getString("password_hash");
                    String fullName = result.getString("full_name");
                    String email = result.getString("email");
                    String role = result.getString("role");

                    if ("STUDENT".equals(role)) {
                        return new Student(
                                userId, userName, passwordHash,
                                fullName, email,
                                result.getInt("student_id"),
                                result.getString("student_department"),
                                result.getInt("academic_year")
                        );
                    }

                    if ("INSTRUCTOR".equals(role)) {
                        return new Instructor(
                                userId, userName, passwordHash,
                                fullName, email,
                                result.getInt("instructor_id"),
                                result.getString("instructor_department")
                        );
                    }

                    if ("ADMIN".equals(role)) {
                        return new Admin(
                                userId, userName, passwordHash,
                                fullName, email
                        );
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Finding User Failed!");
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public boolean addUser(User user) {

        if (user == null) {
            return false;
        }

        String role = user.getRole();

        if (!"ADMIN".equals(role) &&
                !"STUDENT".equals(role) &&
                !"INSTRUCTOR".equals(role)) {
            return false;
        }

        if ("STUDENT".equals(role) && !(user instanceof Student)) {
            return false;
        }

        if ("INSTRUCTOR".equals(role) &&
                !(user instanceof Instructor)) {
            return false;
        }

        String sql = """
                INSERT INTO Users
                (username, password_hash, full_name, email, role)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = DBConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {
                int newUserId;

                try (PreparedStatement statement =
                             connection.prepareStatement(
                                     sql, Statement.RETURN_GENERATED_KEYS)) {

                    statement.setString(1, user.getUsername());
                    statement.setString(2, user.getPasswordHash());
                    statement.setString(3, user.getFullName());
                    statement.setString(4, user.getEmail());
                    statement.setString(5, role);

                    statement.executeUpdate();

                    try (ResultSet keys = statement.getGeneratedKeys()) {

                        if (!keys.next()) {
                            throw new SQLException(
                                    "Could not retrieve the new user ID."
                            );
                        }

                        newUserId = keys.getInt(1);
                    }
                }

                if (user instanceof Student student) {

                    String studentSql = """
                            INSERT INTO Students
                            (user_id, department, academic_year)
                            VALUES (?, ?, ?)
                            """;

                    try (PreparedStatement statement =
                                 connection.prepareStatement(studentSql)) {

                        statement.setInt(1, newUserId);
                        statement.setString(2, student.getDepartment());
                        statement.setInt(3, student.getAcademicYear());

                        statement.executeUpdate();
                    }

                } else if (user instanceof Instructor instructor) {

                    String instructorSql = """
                            INSERT INTO Instructors
                            (user_id, department)
                            VALUES (?, ?)
                            """;

                    try (PreparedStatement statement =
                                 connection.prepareStatement(instructorSql)) {

                        statement.setInt(1, newUserId);
                        statement.setString(2, instructor.getDepartment());

                        statement.executeUpdate();
                    }
                }

                connection.commit();
                return true;

            } catch (SQLException | RuntimeException e) {

                connection.rollback();

                System.out.println("Adding User Failed!");
                System.out.println(e.getMessage());

                return false;

            } finally {
                connection.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Database Transaction Failed!");
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateUser(User user) {

        if (user == null || user.getUserId() <= 0) {
            return false;
        }

        String sql = """
                UPDATE Users
                SET username = ?,
                    full_name = ?,
                    email = ?
                WHERE user_id = ?
                """;

        try (Connection connection = DBConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {
                int rows;

                try (PreparedStatement statement =
                             connection.prepareStatement(sql)) {

                    statement.setString(1, user.getUsername());
                    statement.setString(2, user.getFullName());
                    statement.setString(3, user.getEmail());
                    statement.setInt(4, user.getUserId());

                    rows = statement.executeUpdate();
                }

                if (rows == 0) {
                    connection.rollback();
                    return false;
                }

                if (user instanceof Student student) {

                    String studentSql = """
                            UPDATE Students
                            SET department = ?,
                                academic_year = ?
                            WHERE user_id = ?
                            """;

                    try (PreparedStatement statement =
                                 connection.prepareStatement(studentSql)) {

                        statement.setString(1, student.getDepartment());
                        statement.setInt(2, student.getAcademicYear());
                        statement.setInt(3, student.getUserId());

                        statement.executeUpdate();
                    }

                } else if (user instanceof Instructor instructor) {

                    String instructorSql = """
                            UPDATE Instructors
                            SET department = ?
                            WHERE user_id = ?
                            """;

                    try (PreparedStatement statement =
                                 connection.prepareStatement(instructorSql)) {

                        statement.setString(1, instructor.getDepartment());
                        statement.setInt(2, instructor.getUserId());

                        statement.executeUpdate();
                    }
                }

                connection.commit();
                return true;

            } catch (SQLException e) {

                connection.rollback();

                System.out.println("Updating User Failed!");
                System.out.println(e.getMessage());

                return false;

            } finally {
                connection.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Database Transaction Failed!");
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteUser(int userId) {

        String sql = """
                DELETE FROM Users
                WHERE user_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, userId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Deleting User Failed!");
            System.out.println(e.getMessage());
            return false;
        }
    }
}
