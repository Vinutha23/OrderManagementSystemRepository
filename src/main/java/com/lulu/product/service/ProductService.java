package com.lulu.product.service;

import com.lulu.product.model.Product;
import com.lulu.product.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id " + id));
    }

    public Product createProduct(Product product) {
        if (product.getCategory() == null || product.getCategory().isEmpty()) {
            product.setCategory("Lululemon"); 
        }
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product updatedProduct) {
        return productRepository.findById(id).map(existing -> {
            existing.setName(updatedProduct.getName());
            existing.setDescription(updatedProduct.getDescription());
            existing.setPurchaseRate(updatedProduct.getPurchaseRate());
            existing.setCategory(
                    (updatedProduct.getCategory() == null || updatedProduct.getCategory().isEmpty())
                            ? "Lululemon"
                            : updatedProduct.getCategory()
            );
            return productRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Product not found with id " + id));
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
