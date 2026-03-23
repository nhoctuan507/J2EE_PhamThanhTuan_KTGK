package PhamThanhTuan_2280603575.PhamThanhTuan.service;

import PhamThanhTuan_2280603575.PhamThanhTuan.dto.UserRegistrationDto;
import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Student;

public interface StudentService {
    Student save(UserRegistrationDto registrationDto);
    Student findByUsername(String username);
}
