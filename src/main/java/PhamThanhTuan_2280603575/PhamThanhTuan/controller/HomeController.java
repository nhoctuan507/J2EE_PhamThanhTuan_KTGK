package PhamThanhTuan_2280603575.PhamThanhTuan.controller;

import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Course;
import PhamThanhTuan_2280603575.PhamThanhTuan.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @Autowired
    private CourseService courseService;

    @GetMapping({"/", "/home", "/courses"})
    public String home(
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "5") int size,
            Model model) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Course> coursePage;

        if (keyword != null && !keyword.isEmpty()) {
            coursePage = courseService.searchCourses(keyword, pageable);
            model.addAttribute("keyword", keyword);
        } else {
            coursePage = courseService.getAllCourses(pageable);
        }

        model.addAttribute("courses", coursePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", coursePage.getTotalPages());
        return "home";
    }
}
