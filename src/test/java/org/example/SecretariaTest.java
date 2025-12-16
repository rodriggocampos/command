package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SecretariaTest {

    Secretaria secretaria;
    Disciplina disciplina;

    @BeforeEach
    void setUp() {
        secretaria = new Secretaria();
        disciplina = new Disciplina("Engenharia de Software");
    }

    @Test
    void deveMatricularAluno() {
        Tarefa matriculaAluno = new MatriculaAlunoTarefa(disciplina);
        secretaria.executarTarefa(matriculaAluno);

        assertEquals("Aluno matriculado", disciplina.getSituacao());
    }

    @Test
    void deveCancelarMatriculaAluno() {
        Tarefa cancelarMatricula = new CancelarMatriculaTarefa(disciplina);
        secretaria.executarTarefa(cancelarMatricula);

        assertEquals("Aluno não matriculado", disciplina.getSituacao());
    }

    @Test
    void deveCancelarUltimaMatricula() {
        Tarefa matriculaAluno = new MatriculaAlunoTarefa(disciplina);
        Tarefa cancelarMatricula = new CancelarMatriculaTarefa(disciplina);

        secretaria.executarTarefa(matriculaAluno);
        secretaria.executarTarefa(cancelarMatricula);

        secretaria.cancelarUltimaTarefa();

        assertEquals("Aluno matriculado", disciplina.getSituacao());
    }
}
