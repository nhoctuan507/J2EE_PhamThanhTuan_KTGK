package PhamThanhTuan_2280603575.PhamThanhTuan.service;

import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CourseService {
    Page<Course> getAllCourses(Pageable pageable);
    Page<Course> searchCourses(String keyword, Pageable pageable);
    Course getCourseById(Long id);
    Course saveCourse(Course course);
    void deleteCourse(Long id);
    List<Course> findAll();
}
