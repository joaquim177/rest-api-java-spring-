package br.com.joaquim.todolist.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import br.com.joaquim.todolist.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long>{
    
}   
