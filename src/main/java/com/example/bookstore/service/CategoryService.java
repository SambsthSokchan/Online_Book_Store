package com.example.bookstore.service;

import com.example.bookstore.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public java.util.List<com.example.bookstore.model.Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public com.example.bookstore.model.Category getCategoryById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }
}
