package br.cefetrj.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "turma")
public class Turma extends Entidade {
    public String nome;
    public int numerodeAlunos;
    public String disciplina;


    //get e set
    public int getNumerodeAlunos() {
        return numerodeAlunos;
    }
    public String getDisciplina() {
        return disciplina;
    }
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setNumerodeAlunos(int numerodeAlunos) {
        this.numerodeAlunos = numerodeAlunos;
    }
    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }
}
