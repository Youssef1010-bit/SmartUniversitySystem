
package com.smartuniversity.service;

import com.smartuniversity.model.User;

public class AuthorizationService {

    public boolean hasRole(User user, String requiredRole) {
        if (user == null || user.getRole() == null ||
                requiredRole == null) {
            return false;
        }

        return user.getRole().equals(requiredRole);
    }

    public boolean canManageCourses(User user) {
        return hasRole(user, "ADMIN");
    }

    public boolean canManageUsers(User user) {
        return hasRole(user, "ADMIN");
    }

    public boolean canManageGrades(User user) {
        return hasRole(user, "INSTRUCTOR");
    }

    public boolean canRegisterCourse(User user) {
        return hasRole(user, "STUDENT");
    }
}
