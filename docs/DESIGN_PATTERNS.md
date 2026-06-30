# Design Patterns — Catálogo de Música

Este documento descreve os quatro padrões de projeto aplicados ao **Catálogo de Música**, um sistema simples
de CRUD de músicas em memória. Para cada padrão são apresentados o problema que ele resolve, sua aplicabilidade
e a justificativa concreta para seu uso neste projeto.

## Visão geral da arquitetura

```mermaid
flowchart TD
    Main[Main] --> Facade[CatalogoFacade<br/><i>Facade</i>]
    Facade --> Op[OperacaoMusica<br/><i>Template Method</i>]
    Op --> Cad[CadastroMusica]
    Op --> Atu[AtualizacaoMusica]
    Op --> Exc[ExclusaoMusica]
    Facade --> Repo[MusicaRepository]
    Cad --> Repo
    Atu --> Repo
    Exc --> Repo
    Repo --> Sing[CatalogoSingleton<br/><i>Singleton</i>]
    Main --> Builder[Musica.builder<br/><i>Builder</i>]
    Sing --> Musica[(Lista de Musica)]
```

---

## 1. Singleton — *Criacional* — `CatalogoSingleton`

**O que é / aplicabilidade.** Garante que uma classe tenha **uma única instância** e fornece um ponto global de
acesso a ela. É indicado quando exatamente um objeto deve coordenar um recurso compartilhado (configurações,
conexões, cache, ou — como aqui — um repositório de dados em memória).

**Como foi usado.** A classe `CatalogoSingleton` mantém a lista de músicas. O construtor é `private` e o acesso
se dá apenas por `getInstance()`, que cria a instância sob demanda (*lazy initialization*) e a reutiliza.

```java
private static CatalogoSingleton instancia;
private CatalogoSingleton() {}
public static CatalogoSingleton getInstance() {
    if (instancia == null) instancia = new CatalogoSingleton();
    return instancia;
}
```

**Justificativa no projeto.** O catálogo precisa ser **único** em toda a aplicação: cadastrar, listar, atualizar
e excluir devem operar sobre a *mesma* coleção de músicas. Se cada parte do sistema criasse seu próprio catálogo,
os dados ficariam inconsistentes. O `Main` comprova a unicidade: `instanciaA == instanciaB` retorna `true`.

---

## 2. Builder — *Criacional* — `Musica`

**O que é / aplicabilidade.** Separa a **construção** de um objeto complexo da sua representação, permitindo criar
o objeto passo a passo com uma sintaxe fluente e legível. É útil quando uma classe tem **muitos atributos**,
vários deles opcionais, evitando construtores telescópicos com longas listas de parâmetros.

**Como foi usado.** A entidade `Musica` tem seis atributos (`id`, `titulo`, `artista`, `album`, `genero`, `ano`).
O Builder é gerado pela anotação `@Builder` do **Lombok**, e a criação fica autoexplicativa:

```java
Musica musica = Musica.builder()
        .id(1).titulo("Numb").artista("Linkin Park")
        .album("Meteora").genero("Rock").ano(2003)
        .build();
```

**Justificativa no projeto.** Com um construtor tradicional `new Musica(1, "Numb", "Linkin Park", "Meteora", "Rock", 2003)`
é fácil **trocar a ordem** de parâmetros do mesmo tipo (vários `String`) sem o compilador acusar erro. O Builder
deixa cada valor **nomeado**, tornando o código mais legível, menos suscetível a erros e fácil de estender caso
novos campos sejam adicionados.

---

## 3. Facade — *Estrutural* — `CatalogoFacade`

**O que é / aplicabilidade.** Oferece uma **interface unificada e simplificada** para um subsistema mais complexo,
escondendo do cliente os detalhes de suas várias classes. Indicado quando se quer reduzir o acoplamento entre o
cliente e as partes internas do sistema.

**Como foi usado.** `CatalogoFacade` expõe métodos simples — `cadastrar`, `atualizar`, `excluir`, `listar`,
`buscarPorId` — e internamente orquestra o `MusicaRepository` e as operações de *Template Method*.

```mermaid
flowchart LR
    Client[Main] -->|cadastrar/listar/...| Facade[CatalogoFacade]
    Facade --> Cad[CadastroMusica]
    Facade --> Atu[AtualizacaoMusica]
    Facade --> Exc[ExclusaoMusica]
    Facade --> Repo[MusicaRepository]
```

**Justificativa no projeto.** O `Main` (cliente) **não precisa saber** que cadastrar uma música envolve instanciar
`CadastroMusica`, chamar `executar()` e passar pelo repositório. Ele apenas chama `facade.cadastrar(musica)`.
Isso centraliza o ponto de acesso, reduz o acoplamento e facilita futuras mudanças internas sem afetar o cliente.

---

## 4. Template Method — *Comportamental* — `OperacaoMusica`

**O que é / aplicabilidade.** Define o **esqueleto de um algoritmo** em um método da superclasse, delegando às
subclasses a implementação de etapas específicas, sem alterar a estrutura geral. Indicado quando vários processos
compartilham os **mesmos passos** mudando apenas alguns detalhes.

**Como foi usado.** A classe abstrata `OperacaoMusica` define o método `final executar()` com a sequência fixa
**validar → processar → finalizar**. `processar()` é abstrato; cada subclasse o implementa, e `ExclusaoMusica`
ainda sobrescreve `validar()` para checar se a música existe antes de remover.

```java
public final void executar() {  // passos fixos — não podem ser alterados
    validar();
    processar();   // varia por subclasse
    finalizar();
}
```

```mermaid
classDiagram
    class OperacaoMusica {
        +executar() final
        #validar()
        #processar()* 
        #finalizar()
    }
    OperacaoMusica <|-- CadastroMusica
    OperacaoMusica <|-- AtualizacaoMusica
    OperacaoMusica <|-- ExclusaoMusica
```

**Justificativa no projeto.** Cadastro, atualização e exclusão seguem o **mesmo fluxo** (validar a entrada,
executar a ação no repositório e finalizar), mudando apenas a ação central. O Template Method **elimina a duplicação**
desse fluxo, garante que toda operação passe pela validação e permite que cada operação personalize só o que é
realmente diferente — por exemplo, a exclusão valida a existência da música.

---

## Conclusão

Os quatro padrões atuam de forma **complementar**: o **Builder** constrói as entidades `Musica`; o **Singleton**
garante um único catálogo compartilhado; o **Template Method** padroniza as operações de CRUD; e o **Facade**
oferece ao cliente um único ponto de entrada simples. Juntos, tornam o projeto mais **legível, coeso, com baixo
acoplamento e fácil de manter e estender**.