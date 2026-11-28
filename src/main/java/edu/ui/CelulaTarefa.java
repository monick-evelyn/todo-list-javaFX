package edu.ui;

import javafx.css.PseudoClass;
import javafx.geometry.Pos;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.HBox;

final class CelulaTarefa extends ListCell<Tarefa> {
    private static final PseudoClass CONCLUIDA = PseudoClass.getPseudoClass("concluida");

    final CheckBox chkBoxTarefaConcluida = new CheckBox();
    private final Label lblTituloTarefa = new Label();
    private final HBox linha = new HBox(12, chkBoxTarefaConcluida, lblTituloTarefa);

    CelulaTarefa() {
        linha.setAlignment(Pos.CENTER_LEFT);
        linha.getStyleClass().add("linha");
        lblTituloTarefa.getStyleClass().add("tarefa");
        lblTituloTarefa.setWrapText(true);
    }

    void exibirConclusao(boolean concluida) {
        chkBoxTarefaConcluida.setSelected(concluida);
        lblTituloTarefa.pseudoClassStateChanged(CONCLUIDA, concluida);
    }

    @Override
    protected void updateItem(Tarefa tarefa, boolean vazia) {
        super.updateItem(tarefa, vazia);
        if (vazia || tarefa == null) {
            setGraphic(null);
            return;
        }

        lblTituloTarefa.setText(tarefa.getTitulo());
        chkBoxTarefaConcluida.setAccessibleText("Concluir: " + tarefa.getTitulo());
        exibirConclusao(tarefa.isConcluida());
        setGraphic(linha);
    }
}
