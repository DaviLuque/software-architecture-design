package cafeteria;

import cafeteria.decorator.ExtraDecorator.Chantily;
import cafeteria.decorator.ExtraDecorator.Leite;
import cafeteria.decorator.ExtraDecorator.QueijoExtra;
import cafeteria.factory.ProdutoFactory.CafeFactory;
import cafeteria.factory.ProdutoFactory.SanduicheFactory;
import cafeteria.factory.ProdutoFactory.SucoFactory;
import cafeteria.state.Pedido;
import cafeteria.produto.Produto;
import cafeteria.factory.ProdutoFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    private static final Scanner entrada = new Scanner(System.in);


    private static final Map<Integer, ProdutoFactory> FABRICAS = new LinkedHashMap<>();
    static {
        FABRICAS.put(1, new CafeFactory());
        FABRICAS.put(2, new SucoFactory());
        FABRICAS.put(3, new SanduicheFactory());
    }

    public static void main(String[] args) {
        System.out.println("Bem-vindo à Cafeteria!");

        //Montar o pedido
        List<Produto> itens = new ArrayList<>();

        while (true) {
            mostrarCardapio();
            Produto produto = escolherProduto();       // PADRÃO: Factory Method
            if (produto == null) break;                // 0 = finalizar

            produto = escolherExtras(produto);         // PADRÃO: Decorator
            itens.add(produto);
            System.out.printf("Item adicionado: %s = R$ %.2f%n",
                    produto.getDescricao(), produto.getPreco());
        }

        if (itens.isEmpty()) {
            System.out.println("Nenhum item escolhido. Até logo!");
            return;
        }

        // Acompanhar o pedido
        Pedido pedido = new Pedido(itens.toArray(new Produto[0]));   // PADRÃO: State

        boolean sair = false;
        while (!pedido.isFinalizado() && !sair) {
            System.out.println("\nO que deseja fazer?");
            System.out.println("  1) Avançar etapa");
            System.out.println("  2) Cancelar pedido");
            System.out.println("  3) Processar até o fim (automático)");
            System.out.println("  0) Sair");

            switch (lerOpcao()) {
                case 1: pedido.avancar();   break;
                case 2: pedido.cancelar();  break;
                case 3: pedido.processar(); break;
                case 0: sair = true;        break;
                default: System.out.println("Opção inválida.");
            }
        }

        pedido.imprimirComanda();
        System.out.println("Obrigado pela preferência!");
    }

    //Cardápio
    private static void mostrarCardapio() {

        Produto base = FABRICAS.get(1).criarProduto();

        System.out.println("\n============ CARDÁPIO ============");
        System.out.println(" PRODUTOS");
        FABRICAS.forEach((numero, fabrica) ->
                System.out.println(fabrica.linhaDoCardapio(numero)));
        System.out.println(" EXTRAS (por unidade)");
        System.out.printf("  Leite        + R$ %.2f%n", new Leite(base).getPreco() - base.getPreco());
        System.out.printf("  Chantily     + R$ %.2f%n", new Chantily(base).getPreco() - base.getPreco());
        System.out.printf("  Queijo extra + R$ %.2f%n", new QueijoExtra(base).getPreco() - base.getPreco());
        System.out.println("  0) Finalizar pedido");
        System.out.println("==================================");
        System.out.println("Escolha um produto:");
    }

    //Escolhas


    private static Produto escolherProduto() {
        while (true) {
            int opcao = lerOpcao();
            if (opcao == 0) return null;

            ProdutoFactory fabrica = FABRICAS.get(opcao);
            if (fabrica != null) return fabrica.criarProduto();

            System.out.println("Opção inválida. Escolha 0, 1, 2 ou 3:");
        }
    }


    private static Produto escolherExtras(Produto produto) {
        while (true) {
            System.out.println("Deseja algum extra para " + produto.getDescricao() + "?");
            System.out.println("  1) Leite  2) Chantily  3) Queijo extra  0) Nenhum / concluir");

            switch (lerOpcao()) {
                case 1: produto = new Leite(produto);        break;
                case 2: produto = new Chantily(produto);     break;
                case 3: produto = new QueijoExtra(produto);  break;
                case 0: return produto;
                default: System.out.println("Opção inválida."); continue;
            }
            System.out.printf("  -> %s = R$ %.2f%n", produto.getDescricao(), produto.getPreco());
        }
    }

    //Leitura
    private static int lerOpcao() {
        System.out.print("> ");
        try {
            return Integer.parseInt(entrada.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;                       // texto inválido
        } catch (NoSuchElementException e) {
            return 0;                        // fim da entrada: encerra
        }
    }
}