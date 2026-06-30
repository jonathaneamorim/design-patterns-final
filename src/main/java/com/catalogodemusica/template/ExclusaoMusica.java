package com.catalogodemusica.template;

public class ExclusaoMusica extends OperacaoMusica{

    @Override
    protected void processar() {
        System.out.println("Removendo música");
    }
}