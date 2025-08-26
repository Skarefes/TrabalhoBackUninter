package com.uninter.TrabalhoBackEnd.repository;

import com.uninter.TrabalhoBackEnd.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
