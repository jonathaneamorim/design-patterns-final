package com.catalogodemusica.repository;

import com.catalogodemusica.builder.Musica;
import com.catalogodemusica.singleton.CatalogoSingleton;

import java.util.List;

public class MusicaRepository {

    private final CatalogoSingleton catalogo = CatalogoSingleton.getInstance();

    public void salvar(Musica musica){
        catalogo.getMusicas().add(musica);
    }

    public List<Musica> listar(){
        return catalogo.getMusicas();
    }

    public Musica buscarPorId(int id){
        return catalogo.buscarPorId(id);
    }

    public void atualizar(Musica musicaAtualizada){
        List<Musica> musicas = catalogo.getMusicas();
        for (int i = 0; i < musicas.size(); i++) {
            if (musicas.get(i).getId() == musicaAtualizada.getId()) {
                musicas.set(i, musicaAtualizada);
                return;
            }
        }
    }

    public void remover(Musica musica){
        catalogo.getMusicas().remove(musica);
    }
}