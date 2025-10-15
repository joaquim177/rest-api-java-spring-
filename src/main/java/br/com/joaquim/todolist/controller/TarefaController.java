package br.com.joaquim.todolist.controller;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.joaquim.todolist.model.Tarefa;
import br.com.joaquim.todolist.repository.TarefaRepository;
import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaRepository tarefaRepository;

    @PostMapping
    public Tarefa create(@RequestBody Tarefa tarefa){
        return tarefaRepository.save(tarefa);
    }

    @GetMapping
    public List<Tarefa> list(){
        return tarefaRepository.findAll();
    }
    @GetMapping("{id}")
    public ResponseEntity<Tarefa> listById(@PathVariable("id") long id) {
        Optional<Tarefa> tarefa = tarefaRepository.findById(id);
        if (tarefa.isPresent()) {
            return ResponseEntity.ok(tarefa.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @Transactional
    @PutMapping("{id}")
    public ResponseEntity<Tarefa> update(@PathVariable("id") Long id, @RequestBody Tarefa novaTarefa) {
        Optional<Tarefa> tarefaExistente = tarefaRepository.findById(id);

        if (tarefaExistente.isPresent()) {
            Tarefa tarefa = tarefaExistente.get();
            tarefa.setNome(novaTarefa.getNome());
            tarefa.setResponsavel(novaTarefa.getResponsavel());
            tarefa.setDataEntrega(novaTarefa.getDataEntrega());
            tarefaRepository.save(tarefa);
            return ResponseEntity.ok(tarefa);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @DeleteMapping("{id}")
        public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        if (tarefaRepository.existsById(id)) {
            tarefaRepository.deleteById(id);

            return ResponseEntity.noContent().build(); 

        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
