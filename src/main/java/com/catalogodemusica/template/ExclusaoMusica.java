package com.catalogodemusica.template;

import com.catalogodemusica.builder.Musica;
import com.catalogodemusica.repository.MusicaRepository;

public class ExclusaoMusica extends OperacaoMusica{
    public ExclusaoMusica(MusicaRepository repository, Musica musica) {
        super(repository, musica);
    }

    @Override
    protected void processar() {
        System.out.println("Removendo música: " + musica.getTitulo());
        repository.remover(musica);
    }

    @Override
    protected void validar(){
        if (musica == null || repository.buscarPorId(musica.getId()) == null) {
            throw new IllegalArgumentException("Música não encontrada para exclusão (id: " +
                    (musica != null ? musica.getId() : "null") + ").");
        }
        System.out.println("Música encontrada para exclusão, id: " + musica.getId());
    }
}