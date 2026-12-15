
package com.smartuniversity.service;

import com.smartuniversity.dao.UserDao;
import com.smartuniversity.model.User;
import com.smartuniversity.model.Student;
import com.smartuniversity.model.Instructor;

import org.mindrot.jbcrypt.BCrypt;

public class UserService {

    private UserDao userDao;
    private AuthorizationService authorizationService;

    public UserService(UserDao userDao,
                       AuthorizationService authorizationService) {

        this.userDao = userDao;
        this.authorizationService = authorizationService;
    }

    public boolean addUser(User admin,
                           User newUser,
                           String plainPassword) {

        if (admin == null || newUser == null) {
            return false;
        }

        if (!authorizationService.canManageUsers(admin)) {
            return false;
        }

        if (plainPassword == null || plainPassword.isBlank()) {
            return false;
        }

        if (newUser.getUsername() == null ||
                newUser.getUsername().isBlank() ||
                newUser.getFullName() == null ||
                newUser.getFullName().isBlank() ||
                newUser.getEmail() == null ||
                newUser.getEmail().isBlank()) {
            return false;
        }

        String role = newUser.getRole();

        if ("STUDENT".equals(role)) {

            if (!(newUser instanceof Student student)) {
                return false;
            }

            if (student.getDepartment() == null ||
                    student.getDepartment().isBlank() ||
                    student.getAcademicYear() < 1 ||
                    student.getAcademicYear() > 6) {
                return false;
            }

        } else if ("INSTRUCTOR".equals(role)) {

            if (!(newUser instanceof Instructor instructor)) {
                return false;
            }

            if (instructor.getDepartment() == null ||
                    instructor.getDepartment().isBlank()) {
                return false;
            }

        } else if (!"ADMIN".equals(role)) {
            return false;
        }

        String hashedPassword =
                BCrypt.hashpw(plainPassword, BCrypt.gensalt());

        newUser.setPasswordHash(hashedPassword);

        return userDao.addUser(newUser);
    }

    public boolean updateUser(User admin, User user) {

        if (admin == null || user == null) {
            return false;
        }

        if (!authorizationService.canManageUsers(admin)) {
            return false;
        }

        if (user.getUserId() <= 0) {
            return false;
        }

        if (user.getUsername() == null ||
                user.getUsername().isBlank() ||
                user.getFullName() == null ||
                user.getFullName().isBlank() ||
                user.getEmail() == null ||
                user.getEmail().isBlank()) {
            return false;
        }

        return userDao.updateUser(user);
    }

    public boolean deleteUser(User admin, int userId) {

        if (admin == null ||
                !authorizationService.canManageUsers(admin) ||
                userId <= 0) {
            return false;
        }

        if (admin.getUserId() == userId) {
            return false;
        }

        return userDao.deleteUser(userId);
    }
}
