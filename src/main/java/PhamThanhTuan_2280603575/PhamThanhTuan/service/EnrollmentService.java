package PhamThanhTuan_2280603575.PhamThanhTuan.service;

import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Course;
import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Enrollment;
import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Student;

import java.util.List;

public interface EnrollmentService {
    Enrollment enrollCourse(Student student, Course course);
    List<Enrollment> getEnrollmentsByStudent(Student student);
    boolean isEnrolled(Student student, Course course);
}
