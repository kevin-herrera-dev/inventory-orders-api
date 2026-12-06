package com.kevinherrera.inventoryordersapi.service;

import com.kevinherrera.inventoryordersapi.entity.Category;
import com.kevinherrera.inventoryordersapi.entity.Product;
import com.kevinherrera.inventoryordersapi.repository.CategoryRepository;
import com.kevinherrera.inventoryordersapi.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + id));
    }

    public List<Product> findByCategoryId(Long categoryId) {
        if (!categoryRepository.existsById(categoryId)) {
            throw new IllegalArgumentException("Category not found with id: " + categoryId);
        }
        return productRepository.findByCategoryId(categoryId);
    }

    @Transactional
    public Product create(Product product, Long categoryId) {
        if (productRepository.existsBySku(product.getSku())) {
            throw new IllegalArgumentException("Product already exists with sku: " + product.getSku());
        }
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new IllegalArgumentException("Category not found with id: " + categoryId));

        product.setCategory(category);
        return productRepository.save(product);
    }

    @Transactional
    public Product update(Long id, Product updatedProduct, Long categoryId) {
        Product existing = findById(id);

        if (!existing.getSku().equalsIgnoreCase(updatedProduct.getSku())
                && productRepository.existsBySku(updatedProduct.getSku())) {
            throw new IllegalArgumentException("Product already exists with sku: " + updatedProduct.getSku());
        }

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new IllegalArgumentException("Category not found with id: " + categoryId));

        existing.setSku(updatedProduct.getSku());
        existing.setName(updatedProduct.getName());
        existing.setDescription(updatedProduct.getDescription());
        existing.setPrice(updatedProduct.getPrice());
        existing.setStock(updatedProduct.getStock());
        existing.setCategory(category);

        return productRepository.save(existing);
    }

    @Transactional
    public void deleteById(Long id) {
        Product existing = findById(id);
        productRepository.delete(existing);
    }
}