package com.uninter.TrabalhoBackEnd.model;

import com.uninter.TrabalhoBackEnd.dto.AtualizarTarefaDTO;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Table (name = "tarefas")
@Entity
@Getter
@Setter
public class Tarefa {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    @Column(name = "tarefa")
    private String tarefa;
    @NotNull
    @Column(name = "data_entrega")
    private String dataEntrega;
    @NotBlank
    private String responsavel;

    //Construtor da classe
    public Tarefa(){
        this.tarefa = tarefa;
        this.dataEntrega = dataEntrega;
        this.responsavel = responsavel;
    }

    //Metodo que atualiza as tarefas, atraves das informações do DTO de atualização
    public void atualizar(@Valid AtualizarTarefaDTO dados) {
        if (dados.tarefa() != null){
            this.tarefa = dados.tarefa();
        }
        if (dados.dataEntrega() != null){
            this.dataEntrega = dados.dataEntrega();
        }
        if (dados.responsavel() != null){
            this.responsavel = dados.responsavel();
        }
    }
}
