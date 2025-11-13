package br.cefetrj.to.output;

import java.util.List;

import br.cefetrj.model.Aluno;

public class AlunoTOOutput {
    private Integer id;
    private String nome;
    private String cpf;

    public AlunoTOOutput(Aluno aluno) {
        this.id = aluno.getId();
        this.nome = aluno.getNome();
        this.cpf = aluno.getCpf();
    }

    public Integer getId() {
        return id;
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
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

}