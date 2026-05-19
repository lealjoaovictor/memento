package com.designpatterns.memento;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class EditorTextoTest {
    @Test
    void editorDeveIniciarComConteudoVazio() {
        EditorTexto editor = new EditorTexto();
        assertEquals("", editor.getConteudo());
    }

    @Test
    void deveAcumularTextoAoDigitar() {
        EditorTexto editor = new EditorTexto();
        editor.digitar("Ola");
        editor.digitar(" mundo");
        assertEquals("Ola mundo", editor.getConteudo());
    }

    @Test
    void deveSalvarEEAposRestaurarVoltarAoEstadoSalvo() {
        EditorTexto editor = new EditorTexto();
        editor.digitar("primeiro");
        MementoEditor snapshot = editor.salvar();

        editor.digitar(" segundo");
        assertEquals("primeiro segundo", editor.getConteudo());

        editor.restaurar(snapshot);
        assertEquals("primeiro", editor.getConteudo());
    }

    @Test
    void caretakerDeveGuardarMultiplosSnapshots() {
        EditorTexto editor = new EditorTexto();
        HistoricoEditor historico = new HistoricoEditor();

        editor.digitar("A");
        historico.salvar(editor.salvar());

        editor.digitar("B");
        historico.salvar(editor.salvar());

        editor.digitar("C");
        historico.salvar(editor.salvar());

        assertEquals(3, historico.getQuantidadeSnapshots());
    }

    @Test
    void desfazerDeveRestaurarOSnapshotMaisRecente() {
        EditorTexto editor = new EditorTexto();
        HistoricoEditor historico = new HistoricoEditor();

        editor.digitar("primeiro");
        historico.salvar(editor.salvar());

        editor.digitar(" segundo");
        historico.salvar(editor.salvar());

        editor.digitar(" terceiro");
        assertEquals("primeiro segundo terceiro", editor.getConteudo());

        editor.restaurar(historico.desfazer());
        assertEquals("primeiro segundo", editor.getConteudo());

        editor.restaurar(historico.desfazer());
        assertEquals("primeiro", editor.getConteudo());
    }

    @Test
    void desfazerEmHistoricoVazioDeveRetornarNull() {
        HistoricoEditor historico = new HistoricoEditor();
        assertNull(historico.desfazer());
    }

    @Test
    void desfazerDeveRemoverOSnapshotDoHistorico() {
        EditorTexto editor = new EditorTexto();
        HistoricoEditor historico = new HistoricoEditor();

        editor.digitar("A");
        historico.salvar(editor.salvar());
        editor.digitar("B");
        historico.salvar(editor.salvar());

        assertEquals(2, historico.getQuantidadeSnapshots());
        historico.desfazer();
        assertEquals(1, historico.getQuantidadeSnapshots());
        historico.desfazer();
        assertEquals(0, historico.getQuantidadeSnapshots());
    }

    @Test
    void snapshotDeveSerImutavelEmRelacaoAoEditor() {
        EditorTexto editor = new EditorTexto();
        editor.digitar("texto original");
        MementoEditor snapshot = editor.salvar();

        editor.digitar(" com adicao");

        assertEquals("texto original", snapshot.getConteudo());
    }
}
