
package com.smartuniversity.service;

import com.smartuniversity.dao.CourseDao;
import com.smartuniversity.model.Student;
import com.smartuniversity.model.Course;
import com.smartuniversity.model.StudentCourse;
import com.smartuniversity.model.User;

import java.util.Collections;
import java.util.List;

public class CourseService {

    private CourseDao courseDao;
    private AuthorizationService authorizationService;

    public CourseService(CourseDao courseDao,
                         AuthorizationService authorizationService) {
        this.courseDao = courseDao;
        this.authorizationService = authorizationService;
    }

    // Student operations

    public boolean registerCourse(Student student, int courseId) {
        if (student == null ||
                !authorizationService.canRegisterCourse(student) ||
                courseId <= 0) {
            return false;
        }

        return courseDao.registerCourse(
                student.getStudentId(), courseId
        );
    }

    public boolean dropCourse(Student student, int courseId) {
        if (student == null ||
                !authorizationService.canRegisterCourse(student) ||
                courseId <= 0) {
            return false;
        }

        return courseDao.dropCourse(
                student.getStudentId(), courseId
        );
    }

    public List<Course> getAvailableCourses(Student student) {
        if (student == null ||
                !authorizationService.canRegisterCourse(student)) {
            return Collections.emptyList();
        }

        return courseDao.getAvailableCourses();
    }

    public List<StudentCourse> getStudentCourses(Student student) {
        if (student == null ||
                !authorizationService.canRegisterCourse(student)) {
            return Collections.emptyList();
        }

        return courseDao.getStudentCourses(
                student.getStudentId()
        );
    }

    // Admin operations

    public boolean addCourse(User admin, Course course) {
        if (admin == null || course == null ||
                !authorizationService.canManageCourses(admin)) {
            return false;
        }

        if (course.getName() == null ||
                course.getName().isBlank() ||
                course.getCapacity() <= 0) {
            return false;
        }

        return courseDao.addCourse(course);
    }

    public boolean updateCourse(User admin, Course course) {
        if (admin == null || course == null ||
                !authorizationService.canManageCourses(admin)) {
            return false;
        }

        if (course.getCourseId() <= 0 ||
                course.getName() == null ||
                course.getName().isBlank() ||
                course.getCapacity() <= 0) {
            return false;
        }

        return courseDao.updateCourse(course);
    }

    public boolean deleteCourse(User admin, int courseId) {
        if (admin == null ||
                !authorizationService.canManageCourses(admin) ||
                courseId <= 0) {
            return false;
        }

        return courseDao.deleteCourse(courseId);
    }

    public boolean assignInstructor(User admin,
                                    int courseId,
                                    Integer instructorId) {

        if (admin == null ||
                !authorizationService.canManageCourses(admin) ||
                courseId <= 0) {
            return false;
        }

        if (instructorId != null && instructorId <= 0) {
            return false;
        }

        return courseDao.assignInstructor(courseId, instructorId);
    }
}
