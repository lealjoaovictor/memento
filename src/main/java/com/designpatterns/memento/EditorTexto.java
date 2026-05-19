package com.designpatterns.memento;

public class EditorTexto {
    String conteudo;

    public EditorTexto() {
        this.conteudo = "";
    }

    public void digitar(String texto) {
        this.conteudo = this.conteudo + texto;
    }

    public String getConteudo() {
        return conteudo;
    }

    public MementoEditor salvar() {
        return new MementoEditor(conteudo);
    }

    public void restaurar(MementoEditor mementoEditor) {
        this.conteudo = mementoEditor.getConteudo();
    }
}
