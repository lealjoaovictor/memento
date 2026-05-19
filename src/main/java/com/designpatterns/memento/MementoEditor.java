package com.designpatterns.memento;

public class MementoEditor {
    String conteudo;

    public MementoEditor(String conteudo) {
        this.conteudo = conteudo;
    }

    public String getConteudo() {
        return conteudo;
    }
}
