-- V1__criar_tabela_product.sql
CREATE TABLE tb_products (
    id BIGSERIAL PRIMARY KEY,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    name VARCHAR(255) NOT NULL,
    image_url TEXT NOT NULL,
    description TEXT NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    promotional_price DECIMAL(10, 2) NULL,
    stock_quantity INT NOT NULL,
    ingredients TEXT NOT NULL,
    preparation TEXT NOT NULL,
    nutrition_info TEXT NOT NULL,
    details TEXT NOT NULL,
    category VARCHAR(100) NOT NULL,
    average_rating DECIMAL(2, 1) NULL,
    total_reviews INT NOT NULL DEFAULT 0
);