package org.example;

public class MatriculaAlunoTarefa implements Tarefa {
    private Disciplina disciplina;

    public MatriculaAlunoTarefa(Disciplina disciplina) {
        this.disciplina = disciplina;
    }

    @Override
    public void executar() {
        disciplina.matricularAluno();
    }

    @Override
    public void cancelar() {
        disciplina.cancelarMatricula();
    }
}
