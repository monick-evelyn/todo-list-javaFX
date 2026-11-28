package edu.ui.components;

import javafx.scene.Node;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;

public class MyBackground extends StackPane {

    public MyBackground(Node conteudo) {
        String imagem = getClass().getResource("/images/fundo.jpg").toExternalForm();

        Region fundo = new Region();
        fundo.setStyle("""
            -fx-background-image: url('%s');
            -fx-background-size: cover;
            -fx-background-position: center;
            """.formatted(imagem)
        );

        fundo.setEffect(new GaussianBlur(5));

        getChildren().addAll(fundo, conteudo);
    }
}