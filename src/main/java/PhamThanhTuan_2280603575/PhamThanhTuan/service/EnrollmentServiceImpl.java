package PhamThanhTuan_2280603575.PhamThanhTuan.service;

import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Course;
import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Enrollment;
import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Student;
import PhamThanhTuan_2280603575.PhamThanhTuan.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Override
    public Enrollment enrollCourse(Student student, Course course) {
        if (!isEnrolled(student, course)) {
            Enrollment enrollment = new Enrollment(student, course);
            return enrollmentRepository.save(enrollment);
        }
        return null;
    }

    @Override
    public List<Enrollment> getEnrollmentsByStudent(Student student) {
        return enrollmentRepository.findByStudent(student);
    }

    @Override
    public boolean isEnrolled(Student student, Course course) {
        return enrollmentRepository.existsByStudentAndCourse(student, course);
    }
}
