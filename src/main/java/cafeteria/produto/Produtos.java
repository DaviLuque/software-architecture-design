package cafeteria.produto;


public final class Produtos {
    private Produtos() { }

    public static class Cafe implements Produto {
        @Override public String getDescricao() { return "Café"; }
        @Override public double getPreco()     { return 5.00; }
    }

    public static class Suco implements Produto {
        @Override public String getDescricao() { return "Suco"; }
        @Override public double getPreco()     { return 6.00; }
    }

    public static class Sanduiche implements Produto {
        @Override public String getDescricao() { return "Sanduíche"; }
        @Override public double getPreco()     { return 8.00; }
    }
}