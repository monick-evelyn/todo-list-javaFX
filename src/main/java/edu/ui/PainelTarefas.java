package edu.ui;

import atlantafx.base.theme.Styles;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

final class PainelTarefas extends VBox {
    final Label lblResumoTarefas = new Label("0 pendentes  ·  0 concluídas");
    final TextField txtNovaTarefa = new TextField();
    final Button btnAdicionarTarefa = new Button("Adicionar");
    final Label lblErroValidacao = new Label();
    final ListView<Tarefa> lstTarefas = new ListView<>();
    final Button btnRemoverTarefaSelecionada = new Button("Remover selecionada");

    PainelTarefas() {
        super(16);
        getStyleClass().add("painel");
        setMaxSize(610, 540);

        Label lblTituloPainel = new Label("Minhas tarefas");
        lblTituloPainel.getStyleClass().add("titulo");
        lblResumoTarefas.getStyleClass().add("resumo");
        VBox cabecalho = new VBox(4, lblTituloPainel, lblResumoTarefas);

        txtNovaTarefa.setPromptText("O que você precisa fazer?");
        txtNovaTarefa.setAccessibleText("Nova tarefa");
        btnAdicionarTarefa.getStyleClass().add(Styles.ACCENT);
        HBox.setHgrow(txtNovaTarefa, Priority.ALWAYS);
        HBox entrada = new HBox(10, txtNovaTarefa, btnAdicionarTarefa);

        lblErroValidacao.getStyleClass().add("mensagem");
        lblErroValidacao.setVisible(false);
        lblErroValidacao.managedProperty().bind(lblErroValidacao.visibleProperty());

        lstTarefas.setAccessibleText("Minhas tarefas");
        VBox.setVgrow(lstTarefas, Priority.ALWAYS);

        Label lblTituloListaVazia = new Label("Sua lista está vazia");
        lblTituloListaVazia.getStyleClass().add("vazio-titulo");
        Label lblInstrucaoListaVazia = new Label("Adicione uma tarefa para começar.");
        lblInstrucaoListaVazia.getStyleClass().add("resumo");
        VBox vazio = new VBox(5, lblTituloListaVazia, lblInstrucaoListaVazia);
        vazio.setAlignment(Pos.CENTER);
        lstTarefas.setPlaceholder(vazio);
        btnRemoverTarefaSelecionada.setDisable(true);

        Label lblAtalhoAdicionar = new Label("Enter adiciona a tarefa");
        lblAtalhoAdicionar.getStyleClass().add("resumo");
        Region espaco = new Region();
        HBox.setHgrow(espaco, Priority.ALWAYS);
        HBox rodape = new HBox(12, lblAtalhoAdicionar, espaco, btnRemoverTarefaSelecionada);
        rodape.setAlignment(Pos.CENTER_LEFT);

        getChildren().addAll(cabecalho, entrada, lblErroValidacao, lstTarefas, rodape);
    }
}
