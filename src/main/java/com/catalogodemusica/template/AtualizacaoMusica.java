package com.catalogodemusica.template;

import com.catalogodemusica.builder.Musica;
import com.catalogodemusica.repository.MusicaRepository;

public class AtualizacaoMusica extends OperacaoMusica {

    public AtualizacaoMusica(MusicaRepository repository, Musica musica) {
        super(repository, musica);
    }

    @Override
    protected void processar() {
        System.out.println("Atualizando música: " + musica.getTitulo());
        repository.atualizar(musica);
    }
}

