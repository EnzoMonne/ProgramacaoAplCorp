package br.cefetrj.model;

import jakarta.persistence.*;

@MappedSuperclass
public class Pessoa extends Entidade{

    public String nome;
    public String cpf;

    //get e set
    public String getNome() {
        return nome;
    }
    public String getCpf() {
        return cpf;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
