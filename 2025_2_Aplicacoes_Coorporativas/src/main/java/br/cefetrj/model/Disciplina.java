package br.cefetrj.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "disciplina")
public class Disciplina extends Entidade {
    public String nome;
    public Integer cargaHoraria;


    //get e set
    public String getNome() {
        return nome;
    }
    public int getCargaHoraria() {
        return cargaHoraria;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }
}
