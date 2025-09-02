package dev.produtos.LojaCongeladosProdutos.core.usecases;

import dev.produtos.LojaCongeladosProdutos.core.entities.Product;

public interface criarProdutoCase {
    public Product execute(Product product);
}
