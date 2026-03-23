package PhamThanhTuan_2280603575.PhamThanhTuan.component;

import PhamThanhTuan_2280603575.PhamThanhTuan.entity.*;
import PhamThanhTuan_2280603575.PhamThanhTuan.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Create Roles
        Role adminRole = roleRepository.findByName("ADMIN").orElseGet(() -> {
            Role role = new Role();
            role.setName("ADMIN");
            return roleRepository.save(role);
        });

        Role studentRole = roleRepository.findByName("STUDENT").orElseGet(() -> {
            Role role = new Role();
            role.setName("STUDENT");
            return roleRepository.save(role);
        });

        // Create Admin Student
        if (studentRepository.findByUsername("admin").isEmpty()) {
            Student admin = new Student();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("123456"));
            admin.setEmail("admin@vanlang.edu.vn");
            Set<Role> roles = new HashSet<>();
            roles.add(adminRole);
            admin.setRoles(roles);
            studentRepository.save(admin);
        }

        // Create User Student
        if (studentRepository.findByUsername("user").isEmpty()) {
            Student user = new Student();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("123456"));
            user.setEmail("user@vanlang.edu.vn");
            Set<Role> roles = new HashSet<>();
            roles.add(studentRole);
            user.setRoles(roles);
            studentRepository.save(user);
        }

        // Create Categories and Courses
        if (categoryRepository.count() == 0) {
            Category cat1 = new Category();
            cat1.setName("Lập trình Khung Ứng Dụng");
            categoryRepository.save(cat1);

            Category cat2 = new Category();
            cat2.setName("Công nghệ Phần mềm");
            categoryRepository.save(cat2);

            Category cat3 = new Category();
            cat3.setName("Cơ sở dữ liệu");
            categoryRepository.save(cat3);

            if (courseRepository.count() == 0) {
                Course c1 = new Course();
                c1.setName("Spring Boot Cơ Bản");
                c1.setCredits(3);
                c1.setLecturer("Nguyễn Văn A");
                c1.setCategory(cat1);
                c1.setImage("https://samuelbirocchi.com.br/wp-content/uploads/2020/08/Spring_Boot.png");
                courseRepository.save(c1);

                Course c2 = new Course();
                c2.setName("Ứng dụng J2EE");
                c2.setCredits(4);
                c2.setLecturer("Trần Thị B");
                c2.setCategory(cat1);
                c2.setImage("https://blog.hyperion-info.com/wp-content/uploads/2021/11/java-spring-framework-1024x535.jpg");
                courseRepository.save(c2);

                Course c3 = new Course();
                c3.setName("Nhập môn KTPM");
                c3.setCredits(3);
                c3.setLecturer("Lê Văn C");
                c3.setCategory(cat2);
                c3.setImage("https://saigontest.vn/wp-content/uploads/2021/04/Software_Testing-805x380.jpg");
                courseRepository.save(c3);

                Course c4 = new Course();
                c4.setName("CSDL Quan Hệ MySQL");
                c4.setCredits(3);
                c4.setLecturer("Phạm Văn D");
                c4.setCategory(cat3);
                c4.setImage("https://www.mysql.com/common/logos/logo-mysql-170x115.png");
                courseRepository.save(c4);

                Course c5 = new Course();
                c5.setName("Thiết kế Giao diện");
                c5.setCredits(2);
                c5.setLecturer("Vũ Thị E");
                c5.setCategory(cat2);
                c5.setImage("https://cdn.dribbble.com/users/12015/screenshots/16382902/media/013ed6fa864a784bb5eff0700d117a26.png");
                courseRepository.save(c5);
            }
        }
    }
}
