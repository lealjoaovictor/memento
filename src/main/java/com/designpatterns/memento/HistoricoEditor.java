package com.designpatterns.memento;

import java.util.ArrayList;
import java.util.List;

public class HistoricoEditor {
    List<MementoEditor> mementos;

    public HistoricoEditor() {
        this.mementos = new ArrayList<>();
    }

    public void salvar(MementoEditor mementoEditor) {
        mementos.add(mementoEditor);
    }

    public MementoEditor desfazer() {
        if (mementos.isEmpty()) {
            return null;
        }
        return mementos.remove(mementos.size() - 1);
    }

    public int getQuantidadeSnapshots() {
        return mementos.size();
    }
}
