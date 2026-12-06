package com.kevinherrera.inventoryordersapi.service;

import com.kevinherrera.inventoryordersapi.entity.Category;
import com.kevinherrera.inventoryordersapi.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public Category findById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Category not found with id: " + id));
    }

    @Transactional
    public Category create(Category category) {
        if (categoryRepository.existsByNameIgnoreCase(category.getName())) {
            throw new IllegalArgumentException("Category already exists with name: " + category.getName());
        }
        return categoryRepository.save(category);
    }

    @Transactional
    public Category update(Long id, Category updatedCategory) {
        Category existing = findById(id);
        if (!existing.getName().equalsIgnoreCase(updatedCategory.getName())
                && categoryRepository.existsByNameIgnoreCase(updatedCategory.getName())) {
            throw new IllegalArgumentException("Category already exists with name: " + updatedCategory.getName());
        }
        existing.setName(updatedCategory.getName());
        existing.setDescription(updatedCategory.getDescription());
        return categoryRepository.save(existing);
    }

    @Transactional
    public void deleteById(Long id) {
        Category existing = findById(id);
        categoryRepository.delete(existing);
    }
}