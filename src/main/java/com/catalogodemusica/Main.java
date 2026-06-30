package com.catalogodemusica;

import com.catalogodemusica.CatalogoFacade.CatalogoFacade;
import com.catalogodemusica.builder.Musica;

public class Main {

    public static void main(String[] args) {

        CatalogoFacade facade = new CatalogoFacade();

        Musica musica = Musica.builder()
                .id(1)
                .titulo("Numb")
                .artista("Linkin Park")
                .album("Meteora")
                .genero("Rock")
                .ano(2003)
                .build();

        facade.cadastrar(musica);

        facade.listar().forEach(System.out::println);
    }
}