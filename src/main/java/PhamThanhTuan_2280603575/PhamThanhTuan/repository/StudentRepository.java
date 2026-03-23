package PhamThanhTuan_2280603575.PhamThanhTuan.repository;

import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByUsername(String username);
    Optional<Student> findByEmail(String email);
}
