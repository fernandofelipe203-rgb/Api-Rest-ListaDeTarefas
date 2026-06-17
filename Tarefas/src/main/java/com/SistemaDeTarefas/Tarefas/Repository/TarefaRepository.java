package com.SistemaDeTarefas.Tarefas.Repository;

import com.SistemaDeTarefas.Tarefas.model.Tarefas;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository <Tarefas, Long> {


}
