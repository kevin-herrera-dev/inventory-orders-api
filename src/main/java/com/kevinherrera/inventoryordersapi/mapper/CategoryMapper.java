package com.kevinherrera.inventoryordersapi.mapper;

import com.kevinherrera.inventoryordersapi.dto.CategoryRequest;
import com.kevinherrera.inventoryordersapi.dto.CategoryResponse;
import com.kevinherrera.inventoryordersapi.entity.Category;

public final class CategoryMapper {

    private CategoryMapper() {
    }

    public static Category toEntity(CategoryRequest request) {
        Category category = new Category();
        category.setName(request.name());
        category.setDescription(request.description());
        return category;
    }

    public static CategoryResponse toResponse(Category category) {
        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getDescription()
        );
    }
}
