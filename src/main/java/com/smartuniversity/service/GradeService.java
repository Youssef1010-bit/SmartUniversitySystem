
package com.smartuniversity.service;

import com.smartuniversity.dao.GradeDao;
import com.smartuniversity.dao.InstructorDao;
import com.smartuniversity.model.Instructor;

import java.math.BigDecimal;

public class GradeService {

    private GradeDao gradeDao;
    private InstructorDao instructorDao;
    private AuthorizationService authorizationService;

    public GradeService(GradeDao gradeDao,
                        InstructorDao instructorDao,
                        AuthorizationService authorizationService) {

        this.gradeDao = gradeDao;
        this.instructorDao = instructorDao;
        this.authorizationService = authorizationService;
    }

    public boolean saveGrade(Instructor instructor,
                             int enrollmentId,
                             BigDecimal grade,
                             String remarks) {

        if (instructor == null) {
            return false;
        }

        if (!authorizationService.canManageGrades(instructor)) {
            return false;
        }

        if (enrollmentId <= 0) {
            return false;
        }

        if (grade == null ||
                grade.compareTo(BigDecimal.ZERO) < 0 ||
                grade.compareTo(new BigDecimal("100")) > 0) {
            return false;
        }

        boolean assigned = instructorDao.isInstructorAssignedToEnrollment(
                instructor.getInstructorId(), enrollmentId
        );

        if (!assigned) {
            return false;
        }

        return gradeDao.saveGrade(enrollmentId, grade, remarks);
    }
}
