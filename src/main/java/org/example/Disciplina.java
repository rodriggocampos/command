package org.example;

public class Disciplina {

    private String nome;
    private boolean matriculado;

    public Disciplina(String nome) {
        this.nome = nome;
        this.matriculado = false;
    }

    public String getSituacao() {
        return matriculado ? "Aluno matriculado" : "Aluno não matriculado";
    }

    public void matricularAluno() {
        this.matriculado = true;
    }

    public void cancelarMatricula() {
        this.matriculado = false;
    }
}

