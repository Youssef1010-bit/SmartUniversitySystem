
package com.smartuniversity.dao;

import com.smartuniversity.model.Course;
import com.smartuniversity.model.InstructorStudent;

import java.util.List;

public interface InstructorDao {

    List<Course> getInstructorCourses(int instructorId);

    List<InstructorStudent> getStudentsInCourse(
            int instructorId, int courseId
    );

    boolean isInstructorAssignedToEnrollment(
            int instructorId, int enrollmentId
    );
}
