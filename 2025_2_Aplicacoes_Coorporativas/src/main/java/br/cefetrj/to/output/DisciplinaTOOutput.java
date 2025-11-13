package br.cefetrj.to.output;

import java.util.List;

import br.cefetrj.model.Disciplina;

public class DisciplinaTOOutput {
    private Integer id;
    private String nome;
    private Integer cargaHoraria;

    public DisciplinaTOOutput(Disciplina disciplina) {
        this.id = disciplina.getId();
        this.nome = disciplina.getNome();
        this.cargaHoraria = disciplina.getCargaHoraria();
    }

    public Integer getId() {
        return id;
    }

    public Integer getCargaHoraria() {
        return cargaHoraria;
    }
   

    public String getNome() {
        return nome;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setCargaHoraria(Integer cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

}