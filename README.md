☕ Cafeteria — Padrões de Projeto em Java
Projeto desenvolvido para a disciplina de Arquitetura de Software (IFCE). É uma cafeteria no terminal em que o cliente monta um pedido com produtos e extras e, depois, acompanha o andamento do pedido por etapas.

O objetivo do trabalho é aplicar pelo menos 3 padrões de projeto na estrutura interna do sistema. Este projeto usa:

Categoria
Padrão
Onde é usado
Criacional
Factory Method
Criação dos produtos (café, suco, sanduíche)
Estrutural
Decorator
Extras dos produtos (leite, chantily, queijo extra)
Comportamental
State
Ciclo de vida do pedido (recebido, em preparo, pronto, cancelado)



Funcionalidades
Cardápio com três produtos e três extras, com preços vindos das próprias classes.
Montagem de pedido com vários itens, cada um com quantos extras o cliente quiser.
Comanda com a lista de itens, o total e o estado atual.
Acompanhamento do pedido: avançar etapa, cancelar ou processar automaticamente até o fim.
Regras de cancelamento por etapa (só é possível cancelar enquanto o pedido está Recebido).
Preços
Produto
Preço
Extra
Acréscimo
Café
R$ 5,00
Leite
+ R$ 1,50
Suco
R$ 6,00
Chantily
+ R$ 2,00
Sanduíche
R$ 8,00
Queijo extra
+ R$ 2,50



Estrutura do projeto
src/main/java/cafeteria/
├── Main.java                  # Interface de terminal e fluxo principal
├── produto/
│   ├── Produto.java           # Interface comum (produtos e decorators)
│   └── Produtos.java          # Cafe, Suco e Sanduiche
├── factory/
│   └── ProdutoFactory.java    # Factory Method (Creator + fábricas concretas)
├── decorator/
│   └── ExtraDecorator.java    # Decorator base + Leite, Chantily, QueijoExtra
└── State/
    ├── Pedido.java            # Context do State
    └── EstadoPedido.java      # Interface + Recebido, EmPreparo, Pronto, Cancelado


Padrões aplicados
1. Factory Method (criacional)
Problema: o Main não deveria conhecer as classes concretas dos produtos nem decidir como instanciá-las. Cada produto novo exigiria alterar o Main.

Solução: ProdutoFactory declara o método abstrato criarProduto(). Cada fábrica concreta (CafeFactory, SucoFactory, SanduicheFactory) decide qual produto devolver. A própria classe base usa o factory method em linhaDoCardapio(), sem saber qual produto vai receber.

classDiagram
    class Produto {
        <<interface>>
        +getDescricao() String
        +getPreco() double
    }
    class ProdutoFactory {
        <<abstract>>
        +criarProduto()* Produto
        +linhaDoCardapio(int numero) String
    }
    ProdutoFactory <|-- CafeFactory
    ProdutoFactory <|-- SucoFactory
    ProdutoFactory <|-- SanduicheFactory
    Produto <|.. Cafe
    Produto <|.. Suco
    Produto <|.. Sanduiche
    CafeFactory ..> Cafe : cria
    SucoFactory ..> Suco : cria
    SanduicheFactory ..> Sanduiche : cria

Vantagem: para adicionar um produto novo, basta criar a classe do produto, uma fábrica e uma linha no mapa de fábricas do Main. Nada do que já existe muda.
2. Decorator (estrutural)
Problema: um café pode ter leite, chantily, ambos, em qualquer ordem. Resolver isso com herança exigiria uma subclasse para cada combinação.

Solução: ExtraDecorator implementa a mesma interface Produto e guarda uma referência a outro Produto. Cada extra concreto delega ao produto embrulhado e acrescenta sua descrição e seu preço.

classDiagram
    class Produto {
        <<interface>>
        +getDescricao() String
        +getPreco() double
    }
    class ExtraDecorator {
        <<abstract>>
        #produto Produto
    }
    Produto <|.. Cafe
    Produto <|.. Suco
    Produto <|.. Sanduiche
    Produto <|.. ExtraDecorator
    ExtraDecorator o--> Produto : embrulha
    ExtraDecorator <|-- Leite
    ExtraDecorator <|-- Chantily
    ExtraDecorator <|-- QueijoExtra

Exemplo: new Chantily(new Leite(new Cafe())) resulta em "Café + Leite + Chantily", por R$ 8,50 (5,00 + 1,50 + 2,00).

Vantagem: as combinações são montadas em tempo de execução, e cada extra novo exige apenas uma classe.
3. State (comportamental)
Problema: o pedido reage de forma diferente conforme a etapa. Sem o padrão, avancar() e cancelar() teriam vários if/else sobre o estado.

Solução: Pedido é o Context: guarda o estado atual e delega a ele. Cada estado concreto implementa EstadoPedido, define o que fazer ao avançar ou cancelar e escolhe o próximo estado.

stateDiagram-v2
    [*] --> Recebido
    Recebido --> EmPreparo : avancar
    Recebido --> Cancelado : cancelar
    EmPreparo --> Pronto : avancar
    Pronto --> [*]
    Cancelado --> [*]

Estado atual
Avançar
Cancelar
Recebido
→ Em preparo
→ Cancelado
Em preparo
→ Pronto
Recusado
Pronto (final)
Mensagem, sem mudança
Recusado
Cancelado (final)
Mensagem, sem mudança
Mensagem, sem mudança


Vantagem: cada estado é uma classe isolada. Para incluir uma etapa nova (por exemplo, "Entregue"), cria-se uma classe e ajusta-se a transição do estado anterior.


Como os padrões trabalham juntos
O usuário escolhe um produto: o Factory Method cria o objeto certo.
O usuário adiciona extras: os Decorators embrulham o produto e somam descrição e preço.
O usuário finaliza: os itens vão para um Pedido, que nasce no estado Recebido.
O usuário avança, cancela ou processa: o State define o comportamento em cada etapa.


Como executar
Requisito: JDK 11 ou superior.
Pelo IntelliJ IDEA
Abra o projeto e execute a classe cafeteria.Main.
Pelo terminal
Na raiz do projeto, compile e execute.

Linux/macOS:

javac -d out $(find src/main/java -name "*.java")
java -cp out cafeteria.Main

Windows (PowerShell):

javac -d out (Get-ChildItem -Recurse src/main/java -Filter *.java).FullName
java -cp out cafeteria.Main


Exemplo de uso
Bem-vindo à Cafeteria!

============ CARDÁPIO ============
 PRODUTOS
  1) Café         R$  5.00
  2) Suco         R$  6.00
  3) Sanduíche    R$  8.00
 EXTRAS (por unidade)
  Leite        + R$ 1.50
  Chantily     + R$ 2.00
  Queijo extra + R$ 2.50
  0) Finalizar pedido
==================================
Escolha um produto:
> 1
Deseja algum extra para Café?
  1) Leite  2) Chantily  3) Queijo extra  0) Nenhum / concluir
> 1
  -> Café + Leite = R$ 6.50
> 0
Item adicionado: Café + Leite = R$ 6.50

Depois de finalizar o pedido, o menu de acompanhamento permite avançar a etapa, cancelar ou processar até o fim:

O que deseja fazer?
  1) Avançar etapa
  2) Cancelar pedido
  3) Processar até o fim (automático)
  0) Sair


Possíveis melhorias
Restringir os extras por tipo de produto (hoje é possível pôr queijo extra no café).
Usar BigDecimal no lugar de double para valores em dinheiro.
Separar a impressão da comanda da lógica do Pedido.
Reaproveitar instâncias dos estados, que não guardam dados.
Renomear o pacote State para state, seguindo a convenção do Java.
Adicionar testes unitários para os preços dos decorators e as transições de estado.


Autor
Davi — Tecnologia em Análise e Desenvolvimento de Sistemas, IFCE.
