package edu.ui;

import atlantafx.base.theme.PrimerLight;
import edu.ui.components.MyBackground;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class TarefasApp extends Application {
    private PainelTarefas painel;

    @Override
    public void start(Stage stage) {
        setUserAgentStylesheet(new PrimerLight().getUserAgentStylesheet());

        painel = new PainelTarefas();
        painel.lstTarefas.setCellFactory(controleLista -> criarCelulaTarefa());
        registrarEventos();
        atualizarResumo();

        StackPane.setMargin(painel, new Insets(24));
        MyBackground fundo = new MyBackground(painel);
        Scene cena = new Scene(fundo, 860, 650);
        cena.getStylesheets().add(getClass().getResource("/tarefas.css").toExternalForm());
        stage.setMinWidth(470);
        stage.setMinHeight(420);
        stage.setTitle("Minhas tarefas");
        stage.setScene(cena);
        stage.show();
        painel.txtNovaTarefa.requestFocus();
        adicionarTarefa();
    }

    private void registrarEventos() {
        painel.btnAdicionarTarefa.setOnAction(e -> adicionarTarefa());
        painel.txtNovaTarefa.setOnAction(e -> adicionarTarefa());

        painel.txtNovaTarefa.textProperty().addListener((obs, textoAntigo, novoTexto) -> {
            painel.lblErroValidacao.setVisible(false);
        });

        painel.btnRemoverTarefaSelecionada.setOnAction(e -> removerTarefa());
        painel.lstTarefas.getSelectionModel().selectedItemProperty().addListener(
                (obs, tarefaAntiga, tarefaSelecionada) ->
                        painel.btnRemoverTarefaSelecionada.setDisable(tarefaSelecionada == null)
        );
    }

    private void adicionarTarefa() {
        Tarefa tarefa = new Tarefa(painel.txtNovaTarefa.getText().trim());
        painel.lblErroValidacao.setVisible(false);
        if (!tarefa.getTitulo().isEmpty()) {
            painel.lstTarefas.getItems().add(tarefa);
            painel.txtNovaTarefa.clear();
            painel.txtNovaTarefa.requestFocus();
            atualizarResumo();
            return;
        }
        painel.lblErroValidacao.setText("Tarefa inválida.");
        painel.lblErroValidacao.setVisible(true);
        painel.txtNovaTarefa.requestFocus();
    }

    private CelulaTarefa criarCelulaTarefa() {
        CelulaTarefa celula = new CelulaTarefa();
        celula.chkBoxTarefaConcluida.setOnAction(e -> {
            Tarefa tarefa = celula.getItem();
            if (tarefa != null) {
                marcarTarefa(tarefa, celula.chkBoxTarefaConcluida.isSelected());
                celula.exibirConclusao(tarefa.isConcluida());
            }
        });

        return celula;
    }

    private void marcarTarefa(Tarefa tarefa, boolean concluida) {
        tarefa.setConcluida(concluida);
        atualizarResumo();
    }

    private void removerTarefa() {
        Tarefa tarefaSelecionada = painel.lstTarefas.getSelectionModel().getSelectedItem();

        if (tarefaSelecionada != null) {
            painel.lstTarefas.getItems().remove(tarefaSelecionada);
            atualizarResumo();
        }
    }

    private void atualizarResumo() {
        long total = painel.lstTarefas.getItems().size();
        long concluidas = painel.lstTarefas.getItems().stream().filter(Tarefa::isConcluida).count();
        long pendentes = total - concluidas;
        painel.lblResumoTarefas.setText(pendentes + " tarefas pendentes | " + concluidas + " tarefas concluídas.");
    }
}
