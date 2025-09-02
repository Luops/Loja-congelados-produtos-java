package dev.produtos.LojaCongeladosProdutos.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "tb_products")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private String name;

    private String imageUrl;

    private String description;

    private Double price;

    private Double promotionalPrice;

    private Integer stockQuantity;

    private String ingredients;

    private String preparation;

    private String nutritionalInformation;

    private String details;

    private String category;

    private Double averageRating;

    private Integer totalReviews;
}
