package PhamThanhTuan_2280603575.PhamThanhTuan.service;

import PhamThanhTuan_2280603575.PhamThanhTuan.entity.Category;

import java.util.List;

public interface CategoryService {
    List<Category> findAll();
    Category findById(Long id);
    Category save(Category category);
    void deleteById(Long id);
}
