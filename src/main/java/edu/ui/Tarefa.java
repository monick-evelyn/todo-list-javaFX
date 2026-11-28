package edu.ui;

final class Tarefa {
    private final String titulo;
    private boolean concluida;

    Tarefa(String titulo) {
        this.titulo = titulo;
    }

    String getTitulo() {
        return titulo;
    }

    boolean isConcluida() {
        return concluida;
    }

    void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }
}
