package com.lulu.product.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "products", uniqueConstraints = @UniqueConstraint(columnNames = "name"))
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String description;

    @Column(nullable = false)
    private String category = "Lululemon"; 

    @Column(name = "purchase_rate", nullable = false)
    private BigDecimal purchaseRate; 

    @Column(name = "tax_rate", nullable = false)
    private BigDecimal taxRate = new BigDecimal("0.05"); 

    @Transient
    private BigDecimal totalAmount; 

    public Product() {
        this.category = "Lululemon";
    }

    public Product(String name, String description, BigDecimal purchaseRate, String category) {
        this.name = name;
        this.description = description;
        this.purchaseRate = purchaseRate;
        this.category = (category == null || category.isEmpty()) ? "Lululemon" : category;
        this.taxRate = new BigDecimal("0.05");
    }

    public BigDecimal calculateTotal() {
        if (purchaseRate == null) return BigDecimal.ZERO;
        return purchaseRate.add(purchaseRate.multiply(taxRate));
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) {
        this.category = (category == null || category.isEmpty()) ? "Lululemon" : category;
    }

    public BigDecimal getPurchaseRate() { return purchaseRate; }
    public void setPurchaseRate(BigDecimal purchaseRate) { this.purchaseRate = purchaseRate; }

    public BigDecimal getTaxRate() { return taxRate; }
    public void setTaxRate(BigDecimal taxRate) {
        this.taxRate = new BigDecimal("0.05");
    }

    public BigDecimal getTotalAmount() {
        return calculateTotal();
    }
}
