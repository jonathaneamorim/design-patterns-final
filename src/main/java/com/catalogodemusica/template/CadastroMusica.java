package com.catalogodemusica.template;

import com.catalogodemusica.builder.Musica;
import com.catalogodemusica.repository.MusicaRepository;

public class CadastroMusica extends OperacaoMusica {

    public CadastroMusica(MusicaRepository repository, Musica musica) {
        super(repository, musica);
    }

    @Override
    protected void processar() {
        System.out.println("Cadastrando música: " + musica.getTitulo());
        repository.salvar(musica);
    }
}