package PhamThanhTuan_2280603575.PhamThanhTuan.controller;

import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Course;
import PhamThanhTuan_2280603575.PhamThanhTuan.service.CategoryService;
import PhamThanhTuan_2280603575.PhamThanhTuan.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/courses")
public class AdminCourseController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public String listCourses(Model model) {
        model.addAttribute("courses", courseService.findAll());
        return "admin/course-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("categories", categoryService.findAll());
        return "admin/course-form";
    }

    @PostMapping("/save")
    public String saveCourse(@ModelAttribute("course") Course course,
                             @org.springframework.web.bind.annotation.RequestParam(value = "imageFile", required = false) org.springframework.web.multipart.MultipartFile imageFile) {
        if (imageFile != null && !imageFile.isEmpty()) {
            try {
                String originalName = org.springframework.util.StringUtils.cleanPath(java.util.Objects.requireNonNull(imageFile.getOriginalFilename()));
                String extension = "";
                if(originalName.contains(".")) {
                    extension = originalName.substring(originalName.lastIndexOf("."));
                } else {
                    extension = ".png";
                }
                String fileName = "img_" + java.util.UUID.randomUUID().toString() + extension;
                
                java.nio.file.Path sourcePath = java.nio.file.Paths.get("src/main/resources/static/images/" + fileName);
                java.nio.file.Path targetPath = java.nio.file.Paths.get("target/classes/static/images/" + fileName);
                
                java.nio.file.Files.createDirectories(sourcePath.getParent());
                java.nio.file.Files.createDirectories(targetPath.getParent());
                
                byte[] bytes = imageFile.getBytes();
                java.nio.file.Files.write(sourcePath, bytes);
                java.nio.file.Files.write(targetPath, bytes);
                
                course.setImage("/images/" + fileName);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        courseService.saveCourse(course);
        return "redirect:/admin/courses?success";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Course course = courseService.getCourseById(id);
        if (course == null) {
            return "redirect:/admin/courses?error";
        }
        model.addAttribute("course", course);
        model.addAttribute("categories", categoryService.findAll());
        return "admin/course-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable("id") Long id) {
        courseService.deleteCourse(id);
        return "redirect:/admin/courses?deleted";
    }
}
