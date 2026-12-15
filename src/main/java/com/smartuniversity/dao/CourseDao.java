
package com.smartuniversity.dao;

import com.smartuniversity.model.Course;
import com.smartuniversity.model.StudentCourse;

import java.util.List;

public interface CourseDao {

    // Student operations
    boolean registerCourse(int studentId, int courseId);
    boolean dropCourse(int studentId, int courseId);
    List<Course> getAvailableCourses();
    List<StudentCourse> getStudentCourses(int studentId);

    // Admin operations
    boolean addCourse(Course course);
    boolean updateCourse(Course course);
    boolean deleteCourse(int courseId);
    boolean assignInstructor(int courseId, Integer instructorId);
}
