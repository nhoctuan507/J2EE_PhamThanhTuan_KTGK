package PhamThanhTuan_2280603575.PhamThanhTuan.repository;

import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Enrollment;
import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Student;
import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByStudent(Student student);
    boolean existsByStudentAndCourse(Student student, Course course);
}
