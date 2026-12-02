package cafeteria.state;


public interface EstadoPedido {
    void avancar(Pedido pedido);
    void cancelar(Pedido pedido);
    String getNome();

    default boolean isFinal() { return false; }
}

class Recebido implements EstadoPedido {
    @Override public void avancar(Pedido p)  { p.setEstado(new EmPreparo()); }
    @Override public void cancelar(Pedido p) { p.setEstado(new Cancelado()); }
    @Override public String getNome() { return "Recebido"; }
}

class EmPreparo implements EstadoPedido {
    @Override public void avancar(Pedido p)  { p.setEstado(new Pronto()); }
    @Override public void cancelar(Pedido p) {
        System.out.println("   Não é possível cancelar: pedido já está em preparo.");
    }
    @Override public String getNome() { return "Em preparo"; }
}

class Pronto implements EstadoPedido {
    @Override public void avancar(Pedido p)  {
        System.out.println("   Pedido já está pronto. Fim do fluxo.");
    }
    @Override public void cancelar(Pedido p) {
        System.out.println("   Não é possível cancelar: pedido já está pronto.");
    }
    @Override public String getNome() { return "Pronto"; }
    @Override public boolean isFinal() { return true; }
}

class Cancelado implements EstadoPedido {
    @Override public void avancar(Pedido p)  {
        System.out.println("   Pedido cancelado: não pode avançar.");
    }
    @Override public void cancelar(Pedido p) {
        System.out.println("   Pedido já está cancelado.");
    }
    @Override public String getNome() { return "Cancelado"; }
    @Override public boolean isFinal() { return true; }
}