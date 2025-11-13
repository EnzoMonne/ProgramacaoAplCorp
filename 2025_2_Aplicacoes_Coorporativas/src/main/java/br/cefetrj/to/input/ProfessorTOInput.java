package br.cefetrj.to.input;

import java.io.Serializable;

import br.cefetrj.model.Professor;

public class ProfessorTOInput implements Serializable {
    private String nome;
    private String cpf;
    private Integer id;
    private String diploma;

    public ProfessorTOInput() {
    }

    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getDiploma() {
        return diploma;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDiploma(String diploma) {
        this.diploma = diploma;
    }

    public Professor build() {
        var professor = new Professor();
        professor.setId(id);
        professor.setNome(nome);
        professor.setCpf(cpf);
        professor.setDiploma(diploma);
        return professor;
    }
}