package org.example;

public class CancelarMatriculaTarefa implements Tarefa {

    private Disciplina disciplina;

    public CancelarMatriculaTarefa(Disciplina disciplina) {
        this.disciplina = disciplina;
    }

    @Override
    public void executar() {
        disciplina.cancelarMatricula();
    }

    @Override
    public void cancelar() {
        disciplina.matricularAluno();
    }
}

