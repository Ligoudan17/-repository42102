package com.hrms.resume.service;

import com.hrms.resume.entity.Category;
import com.hrms.resume.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public Optional<Category> findById(Long id) {
        return categoryRepository.findById(id);
    }

    public Optional<Category> findByName(String name) {
        return categoryRepository.findByName(name);
    }

    public Category save(Category category) {
        if (categoryRepository.existsByName(category.getName())) {
            throw new RuntimeException("分类名称已存在");
        }
        return categoryRepository.save(category);
    }

    public Category update(Category category) {
        Optional<Category> existingCategory = categoryRepository.findById(category.getId());
        if (existingCategory.isPresent()) {
            Category cat = existingCategory.get();
            if (!cat.getName().equals(category.getName()) && 
                categoryRepository.existsByName(category.getName())) {
                throw new RuntimeException("分类名称已存在");
            }
            cat.setName(category.getName());
            cat.setDescription(category.getDescription());
            return categoryRepository.save(cat);
        }
        throw new RuntimeException("分类不存在");
    }

    public void delete(Long id) {
        categoryRepository.deleteById(id);
    }
}
