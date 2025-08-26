package com.uninter.TrabalhoBackEnd.dto;

public record AtualizarTarefaDTO(
        //Criei um objeto de transferencias de dados para facilitar a atualização dos objetos
        String tarefa,
        String dataEntrega,
        String responsavel
) {}
