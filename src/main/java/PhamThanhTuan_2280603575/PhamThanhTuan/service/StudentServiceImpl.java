package PhamThanhTuan_2280603575.PhamThanhTuan.service;

import PhamThanhTuan_2280603575.PhamThanhTuan.dto.UserRegistrationDto;
import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Role;
import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Student;
import PhamThanhTuan_2280603575.PhamThanhTuan.repository.RoleRepository;
import PhamThanhTuan_2280603575.PhamThanhTuan.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Student save(UserRegistrationDto registrationDto) {
        Student student = new Student();
        student.setUsername(registrationDto.getUsername());
        student.setPassword(passwordEncoder.encode(registrationDto.getPassword()));
        student.setEmail(registrationDto.getEmail());

        // Assign default role "STUDENT"
        Optional<Role> roleOpt = roleRepository.findByName("STUDENT");
        Role role;
        if (roleOpt.isPresent()) {
            role = roleOpt.get();
        } else {
            role = new Role("STUDENT");
            roleRepository.save(role);
        }
        student.getRoles().add(role);

        return studentRepository.save(student);
    }

    @Override
    public Student findByUsername(String username) {
        return studentRepository.findByUsername(username).orElse(null);
    }
}
