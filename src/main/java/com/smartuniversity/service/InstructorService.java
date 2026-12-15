
package com.smartuniversity.service;

import com.smartuniversity.dao.InstructorDao;
import com.smartuniversity.model.Course;
import com.smartuniversity.model.Instructor;
import com.smartuniversity.model.InstructorStudent;

import java.util.Collections;
import java.util.List;

public class InstructorService {

    private InstructorDao instructorDao;
    private AuthorizationService authorizationService;

    public InstructorService(InstructorDao instructorDao,
                             AuthorizationService authorizationService) {
        this.instructorDao = instructorDao;
        this.authorizationService = authorizationService;
    }

    public List<Course> getMyCourses(Instructor instructor) {
        if (instructor == null ||
                !authorizationService.canManageGrades(instructor)) {
            return Collections.emptyList();
        }

        return instructorDao.getInstructorCourses(
                instructor.getInstructorId()
        );
    }

    public List<InstructorStudent> getMyStudents(
            Instructor instructor, int courseId) {

        if (instructor == null ||
                !authorizationService.canManageGrades(instructor) ||
                courseId <= 0) {
            return Collections.emptyList();
        }

        return instructorDao.getStudentsInCourse(
                instructor.getInstructorId(), courseId
        );
    }
}
