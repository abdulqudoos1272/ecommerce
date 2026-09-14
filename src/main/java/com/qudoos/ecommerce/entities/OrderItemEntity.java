package com.qudoos.ecommerce.entities;
import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "order_item")
@Table(name = "order_item")
public class OrderItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id",nullable = false)
    @NotNull(message = "Order is required")
    private OrderEntity order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id",nullable = false)
    @NotNull(message = "Product is required")
    private ProductEntity product;

    @Column(name = "product_name",nullable = false)
    @NotBlank(message = "Product name is required")
    private String productName;

    @Column(name = "price",nullable = false)
    @NotNull(message = "Price is required")
    @Positive(message = "Price nust be positive")
    private double price;

    @Column(name = "quantity",nullable = false)
    @NotNull(message = "Quantity is required")
    @Min(value = 1,message = "Quantity is at least one")
    private Integer quantity;

    @Column(name = "created_at",updatable = false)
    private LocalDateTime createAt;

    @PrePersist
    protected void onCreate(){
        createAt=LocalDateTime.now();
    }
}