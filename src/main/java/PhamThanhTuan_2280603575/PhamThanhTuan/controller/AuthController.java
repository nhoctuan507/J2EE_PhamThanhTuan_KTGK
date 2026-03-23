package PhamThanhTuan_2280603575.PhamThanhTuan.controller;

import PhamThanhTuan_2280603575.PhamThanhTuan.dto.UserRegistrationDto;
import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Student;
import PhamThanhTuan_2280603575.PhamThanhTuan.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new UserRegistrationDto());
        return "register";
    }

    @PostMapping("/register")
    public String registerUserAccount(@Valid @ModelAttribute("user") UserRegistrationDto registrationDto,
                                      BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "register";
        }
        
        // Check if username already exists
        Student existing = studentService.findByUsername(registrationDto.getUsername());
        if (existing != null) {
            result.rejectValue("username", null, "There is already an account registered with that username");
            return "register";
        }

        studentService.save(registrationDto);
        return "redirect:/register?success";
    }
}
