package com.uninter.TrabalhoBackEnd.controller;

import com.uninter.TrabalhoBackEnd.dto.AtualizarTarefaDTO;
import com.uninter.TrabalhoBackEnd.model.Tarefa;
import com.uninter.TrabalhoBackEnd.repository.TarefaRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaRepository tarefaRepository;

    @PostMapping
    @Transactional
    //Metodo que cria uma tarefa atravez da classe tarefa e salva no repositorio
    public ResponseEntity<Tarefa> adicionarTarefa(@RequestBody @Valid Tarefa tarefa){
        tarefaRepository.save(tarefa);
        return ResponseEntity.ok(tarefa);
    }

    //Metodo que visualisa a lista de todas as tarefas
    @GetMapping
    public ResponseEntity<List<Tarefa>> listarTarefa(){
        var tarefa = tarefaRepository.findAll();
        return ResponseEntity.ok(tarefa);
    }

    //Metodo que vasculha uma determinada tarefa pelo seu Id
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> listarPorId(@PathVariable Long id){
        return tarefaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
        //Ele retorna uma tarefa que é opcional (findById), sendo que possa existir ou não,
        // depois se tiver presente ele roda o valor dentro do map e da a resposta ok (200),
        // caso estiver vazio (orElse), ele retorna um erro 404 e sem nada no corpo
    }

    //Metodo que atualiza uma tarefa ja existente, pegando um trecho da Url que é o ID e um objeto que é o atualizarTarefaDTO com os dado a serem atualizados
    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<Tarefa> attTarefa(@PathVariable Long id, @RequestBody @Valid AtualizarTarefaDTO dto){
        return tarefaRepository.findById(id)
                .map(tarefa -> {
            tarefa.atualizar(dto);
            return ResponseEntity.ok(tarefa);
        }) .orElse(ResponseEntity.notFound().build());
        //Retorna uma tarefa opcional (findById) se encontrar o Id, caso encontre ele vai pegar a tarefa selecionada e atualizar com o metodo da classe atualizar
        // se der certo ele retorna 200 ok, se não (or else) ele reotrna um corpo vazio com o erro 404
    }

    // Metodo que exclui uma tarefa determinada pelo Id
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity deletarTarefa(@PathVariable Long id){
        var tarefa = tarefaRepository.getReferenceById(id);
        tarefaRepository.delete(tarefa);
        return ResponseEntity.noContent().build();
    }
}
