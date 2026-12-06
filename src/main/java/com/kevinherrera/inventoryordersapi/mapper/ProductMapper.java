package com.kevinherrera.inventoryordersapi.mapper;

import com.kevinherrera.inventoryordersapi.dto.ProductRequest;
import com.kevinherrera.inventoryordersapi.dto.ProductResponse;
import com.kevinherrera.inventoryordersapi.entity.Category;
import com.kevinherrera.inventoryordersapi.entity.Product;

public final class ProductMapper {

    private ProductMapper() {
    }

    // La categoría NO se asigna aquí: el ProductService la busca por categoryId.
    public static Product toEntity(ProductRequest request) {
        Product product = new Product();
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setStock(request.stock());
        return product;
    }

    public static ProductResponse toResponse(Product product) {
        Category category = product.getCategory();
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStock(),
                category != null ? category.getId() : null,
                category != null ? category.getName() : null
        );
    }
}