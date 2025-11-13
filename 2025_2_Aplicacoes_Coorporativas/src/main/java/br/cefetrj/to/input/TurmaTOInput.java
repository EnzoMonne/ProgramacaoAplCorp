package br.cefetrj.to.input;

import java.io.Serializable;

import br.cefetrj.model.Turma;

public class TurmaTOInput implements Serializable {
    private String nome;
    private int numerodeAlunos;
    private String disciplina;
    private Integer id;

    public TurmaTOInput() {
    }

    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDisciplina() {
        return disciplina;
    }
    
    public int getNumeroAlunos() {
        return numerodeAlunos;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public void setNumeroAlunos(int numerodeAlunos) {
        this.numerodeAlunos = numerodeAlunos;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Turma build() {
        var turma = new Turma();
        turma.setId(id);
        turma.setNome(nome);
        turma.setDisciplina(disciplina);
        turma.setNumerodeAlunos(numerodeAlunos);
        return turma;
    }
}