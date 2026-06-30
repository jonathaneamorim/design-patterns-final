package com.catalogodemusica.template;

public abstract class OperacaoMusica {

    public final void executar(){
        validar();
        processar();
        finalizar();
    }

    protected void validar(){
        System.out.println("Validando...");
    }

    protected abstract void processar();

    protected void finalizar(){
        System.out.println("Operação realizada!");
    }

}