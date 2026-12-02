package cafeteria.factory;

import cafeteria.produto.Produto;
import cafeteria.produto.Produtos;


public abstract class ProdutoFactory {


    public abstract Produto criarProduto();


    public String linhaDoCardapio(int numero) {
        Produto produto = criarProduto();
        return String.format("  %d) %-12s R$ %5.2f",
                numero, produto.getDescricao(), produto.getPreco());
    }

    public static class CafeFactory extends ProdutoFactory {
        @Override public Produto criarProduto() { return new Produtos.Cafe(); }
    }

    public static class SucoFactory extends ProdutoFactory {
        @Override public Produto criarProduto() { return new Produtos.Suco(); }
    }

    public static class SanduicheFactory extends ProdutoFactory {
        @Override public Produto criarProduto() { return new Produtos.Sanduiche(); }
    }
}