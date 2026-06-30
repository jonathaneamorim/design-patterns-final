package com.catalogodemusica.template;

import com.catalogodemusica.builder.Musica;
import com.catalogodemusica.repository.MusicaRepository;

public abstract class OperacaoMusica {
    protected final MusicaRepository repository;
    protected final Musica musica;

    protected OperacaoMusica(MusicaRepository repository, Musica musica) {
        this.repository = repository;
        this.musica = musica;
    }

    public final void executar(){
        validar();
        processar();
        finalizar();
    }

    protected void validar(){
        if (musica == null || musica.getTitulo() == null || musica.getTitulo().isBlank()) {
            throw new IllegalArgumentException("Música inválida: título é obrigatório.");
        }
    }

    protected abstract void processar();

    protected void finalizar(){
        System.out.println("Finalizado");
    }
}