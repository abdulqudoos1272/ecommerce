package com.qudoos.ecommerce.entities;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "address")
@Table(name = "address")
public class AddressEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "house_number", nullable = false)
    @NotBlank(message = "House Number cannot be empty")
    private String houseNumber;

    @Column(name = "street", nullable = false)
    @NotBlank(message = "Street cannot be empty")
    private String street;

    @Column(name = "city", nullable = false)
    @NotBlank(message = "City cannot be empty")
    private String city;


    @Column(name = "zip_code", nullable = false)
    @NotBlank(message = "Zip code cannot be empty")
    private String zipCode;

    @Column(name = "country", nullable = false)
    @NotBlank(message = "Country cannot be empty")
    private String country;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable =  false)
    @NotNull(message = "User cannot be null")
    @JsonIgnoreProperties({"address"})
    private UserEntity user;

    @OneToMany(mappedBy = "address")
    private List<OrderEntity> orders;

    @Column(name = "created_at",updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
