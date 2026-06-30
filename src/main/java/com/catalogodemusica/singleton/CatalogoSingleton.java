package com.catalogodemusica.singleton;

import com.catalogodemusica.builder.Musica;

import java.util.ArrayList;
import java.util.List;

public class CatalogoSingleton {

    private static CatalogoSingleton instancia;

    private List<Musica> musicas = new ArrayList<>();

    private CatalogoSingleton(){}

    public static CatalogoSingleton getInstance(){

        if(instancia == null){
            instancia = new CatalogoSingleton();
        }

        return instancia;
    }

    public List<Musica> getMusicas(){
        return musicas;
    }

}