package com.catalogodemusica.template;

public class CadastroMusica extends OperacaoMusica{

    @Override
    protected void processar() {
        System.out.println("Cadastrando música");
    }
}