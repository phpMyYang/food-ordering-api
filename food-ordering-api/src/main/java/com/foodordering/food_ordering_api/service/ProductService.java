package com.foodordering.food_ordering_api.service;

import com.foodordering.food_ordering_api.model.Product;
import com.foodordering.food_ordering_api.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    // 1. Get all products (Para sa Menu)
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // 2. Add new product (Para sa Admin)
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // 3. Update Product
    public Product updateProduct(Long id, Product productDetails) {
        // Hanapin muna kung existing. Kung hindi, throw error.
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Update values
        product.setName(productDetails.getName());
        product.setDescription(productDetails.getDescription());
        product.setPrice(productDetails.getPrice());
        product.setStock(productDetails.getStock());
        product.setImageUrl(productDetails.getImageUrl());

        // Save changes
        return productRepository.save(product);
    }

    // 4. Delete Product
    public void deleteProduct(Long id) {
        // Check kung existing, kung hindi throw error
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found");
        }

        // Delete
        productRepository.deleteById(id);
    }
}
