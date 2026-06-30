package com.catalogodemusica.CatalogoFacade;

import com.catalogodemusica.builder.Musica;
import com.catalogodemusica.repository.MusicaRepository;

import java.util.List;

public class CatalogoFacade {

    private MusicaRepository repository =
            new MusicaRepository();

    public void cadastrar(Musica musica){
        repository.salvar(musica);
    }

    public List<Musica> listar(){
        return repository.listar();
    }

    public void excluir(Musica musica){
        repository.remover(musica);
    }

}