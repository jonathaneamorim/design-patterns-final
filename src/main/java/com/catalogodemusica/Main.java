package com.catalogodemusica;

import com.catalogodemusica.CatalogoFacade.CatalogoFacade;
import com.catalogodemusica.builder.Musica;
import com.catalogodemusica.singleton.CatalogoSingleton;

public class Main {
    public static void main(String[] args) {

        // Facade: ponto único de acesso
        CatalogoFacade facade = new CatalogoFacade();

        // BUILDER: construção de objetos
        System.out.println("Construindo músicas...");
        Musica musica1 = Musica.builder()
                .id(1)
                .titulo("Numb")
                .artista("Linkin Park")
                .album("Meteora")
                .genero("Rock")
                .ano(2003)
                .build();

        Musica musica2 = Musica.builder()
                .id(2)
                .titulo("Lose Yourself")
                .artista("Eminem")
                .album("8 Mile")
                .genero("Hip Hop")
                .ano(2002)
                .build();

        Musica musica3 = Musica.builder()
                .id(3)
                .titulo("Garota de Ipanema")
                .artista("Tom Jobim")
                .album("Getz/Gilberto")
                .genero("Bossa Nova")
                .ano(1964)
                .build();

        System.out.println();

        // Template Method: Create
        System.out.println("Cadastrando músicas...");
        facade.cadastrar(musica1);
        facade.cadastrar(musica2);
        facade.cadastrar(musica3);

        System.out.println();
        System.out.println();

        // Template Method: Read
        System.out.println("Listando catálogo");
        facade.listar().forEach(System.out::println);

        System.out.println();
        System.out.println();

        // SINGLETON: Existe apenas uma instância do catálogo
        CatalogoSingleton instanciaA = CatalogoSingleton.getInstance();
        CatalogoSingleton instanciaB = CatalogoSingleton.getInstance();
        System.out.println("Mesma instância? " + (instanciaA == instanciaB));
        System.out.println("Total de músicas no catálogo (via Singleton): " + instanciaA.getMusicas().size());

        System.out.println();
        System.out.println();

        // Template Method: Update
        System.out.println("Atualizando música de id 2...");
        Musica musicaAtualizada = Musica.builder()
                .id(2)
                .titulo("Lose Yourself (Remaster)")
                .artista("Eminem")
                .album("8 Mile - Soundtrack")
                .genero("Hip Hop")
                .ano(2002)
                .build();
        facade.atualizar(musicaAtualizada);

        System.out.println();
        System.out.println();

        // Template Method: Read
        System.out.println("Listando catálogo após atualização");
        facade.listar().forEach(System.out::println);

        System.out.println();
        System.out.println();

        // Template Method: Delete
        System.out.println("Excluindo música de id 1...");
        facade.excluir(musica1);

        System.out.println();
        System.out.println();

        System.out.println("Listando catálogo final");
        facade.listar().forEach(System.out::println);
    }
}