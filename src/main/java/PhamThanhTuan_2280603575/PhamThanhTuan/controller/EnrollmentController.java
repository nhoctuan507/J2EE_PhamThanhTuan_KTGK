package PhamThanhTuan_2280603575.PhamThanhTuan.controller;

import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Course;
import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Student;
import PhamThanhTuan_2280603575.PhamThanhTuan.service.CourseService;
import PhamThanhTuan_2280603575.PhamThanhTuan.service.EnrollmentService;
import PhamThanhTuan_2280603575.PhamThanhTuan.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private StudentService studentService;

    @PostMapping("/enroll/{courseId}")
    public String enroll(@PathVariable("courseId") Long courseId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || auth.getName().equals("anonymousUser")) {
            return "redirect:/login";
        }

        Student student = studentService.findByUsername(auth.getName());
        Course course = courseService.getCourseById(courseId);

        if (student != null && course != null) {
            boolean isEnrolled = enrollmentService.isEnrolled(student, course);
            if (!isEnrolled) {
                enrollmentService.enrollCourse(student, course);
                return "redirect:/my-courses?success";
            } else {
                return "redirect:/course/" + courseId + "?alreadyEnrolled";
            }
        }
        return "redirect:/courses";
    }

    @GetMapping("/my-courses")
    public String myCourses(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Student student = studentService.findByUsername(auth.getName());
        
        if (student != null) {
            model.addAttribute("enrollments", enrollmentService.getEnrollmentsByStudent(student));
        }
        return "my-courses";
    }

    @GetMapping("/course/{id}")
    public String viewCourseDetails(@PathVariable("id") Long id, Model model) {
        Course course = courseService.getCourseById(id);
        if (course == null) {
            return "redirect:/courses";
        }
        model.addAttribute("course", course);
        
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !auth.getName().equals("anonymousUser")) {
            Student student = studentService.findByUsername(auth.getName());
            boolean isEnrolled = enrollmentService.isEnrolled(student, course);
            model.addAttribute("isEnrolled", isEnrolled);
        } else {
            model.addAttribute("isEnrolled", false);
        }
        
        return "course-details";
    }
}
