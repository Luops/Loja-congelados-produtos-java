package dev.produtos.LojaCongeladosProdutos.core.entities;

import java.time.LocalDateTime;

public record Product(
        Long id,

        LocalDateTime createdAt,

        LocalDateTime updatedAt,

        String name,

        String imageUrl,

        String description,

        Double price,

        Double promotionalPrice,

        Integer stockQuantity,

        String ingredients,

        String preparation,

        String nutritionalInformation,

        String details,

        String category,

        Double averageRating,

        Integer totalReviews
        ) {}
