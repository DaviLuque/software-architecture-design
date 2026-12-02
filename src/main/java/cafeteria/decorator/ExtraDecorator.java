package cafeteria.decorator;

import cafeteria.produto.Produto;

public abstract class ExtraDecorator implements Produto {
    protected final Produto produto;          // objeto decorado

    public ExtraDecorator(Produto produto) {
        this.produto = produto;
    }

    public static class Leite extends ExtraDecorator {
        public Leite(Produto produto) { super(produto); }
        @Override public String getDescricao() { return produto.getDescricao() + " + Leite"; }
        @Override public double getPreco()     { return produto.getPreco() + 1.50; }
    }

    public static class Chantily extends ExtraDecorator {
        public Chantily(Produto produto) { super(produto); }
        @Override public String getDescricao() { return produto.getDescricao() + " + Chantily"; }
        @Override public double getPreco()     { return produto.getPreco() + 2.00; }
    }

    public static class QueijoExtra extends ExtraDecorator {
        public QueijoExtra(Produto produto) { super(produto); }
        @Override public String getDescricao() { return produto.getDescricao() + " + Queijo extra"; }
        @Override public double getPreco()     { return produto.getPreco() + 2.50; }
    }
}