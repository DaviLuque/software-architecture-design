package cafeteria.state;

import cafeteria.produto.Produto;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class Pedido {
    private final List<Produto> produtos = new ArrayList<>();
    private EstadoPedido estado = new Recebido();

    public Pedido(Produto... itens) {
        produtos.addAll(Arrays.asList(itens));
        imprimirComanda();
    }


    void setEstado(EstadoPedido novo) {
        this.estado = novo;
        System.out.println(">> Estado: " + novo.getNome());
    }

    public void avancar()  { estado.avancar(this); }
    public void cancelar() { estado.cancelar(this); }


    public void processar() {
        while (!estado.isFinal()) {
            pausa(800);
            estado.avancar(this);
        }
    }

    public String getEstadoAtual() { return estado.getNome(); }

    public boolean isFinalizado() { return estado.isFinal(); }

    public double getTotal() {
        double total = 0;
        for (Produto p : produtos) total += p.getPreco();
        return total;
    }

    public void imprimirComanda() {
        String linha = "=".repeat(42);
        System.out.println();
        System.out.println(linha);
        System.out.println("                 COMANDA");
        System.out.println(linha);
        for (Produto p : produtos) {
            System.out.printf("  %-30s R$ %6.2f%n", p.getDescricao(), p.getPreco());
        }
        System.out.println("-".repeat(42));
        System.out.printf("  %-30s R$ %6.2f%n", "TOTAL", getTotal());
        System.out.println("  Estado: " + estado.getNome());
        System.out.println(linha);
    }

    private void pausa(long ms) {
        try { Thread.sleep(ms); }
        catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}