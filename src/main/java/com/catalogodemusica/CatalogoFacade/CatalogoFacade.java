package com.catalogodemusica.CatalogoFacade;

import com.catalogodemusica.builder.Musica;
import com.catalogodemusica.repository.MusicaRepository;
import com.catalogodemusica.template.AtualizacaoMusica;
import com.catalogodemusica.template.CadastroMusica;
import com.catalogodemusica.template.ExclusaoMusica;

import java.util.List;

public class CatalogoFacade {

    private final MusicaRepository repository = new MusicaRepository();

    public void cadastrar(Musica musica){
        new CadastroMusica(repository, musica).executar();
    }

    public void atualizar(Musica musica){
        new AtualizacaoMusica(repository, musica).executar();
    }

    public void excluir(Musica musica){
        new ExclusaoMusica(repository, musica).executar();
    }

    public List<Musica> listar(){
        return repository.listar();
    }

    public Musica buscarPorId(int id){
        return repository.buscarPorId(id);
    }
}