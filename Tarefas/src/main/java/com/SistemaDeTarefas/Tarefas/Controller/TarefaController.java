package com.SistemaDeTarefas.Tarefas.Controller;

import com.SistemaDeTarefas.Tarefas.Repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/tarefas")
public class TarefaController {
    @Autowired
    private TarefaRepository repository;

    @GetMapping
    public String teste (){
       return "api funcionando";
    }

    @PostMapping
    public String salvar() {
        return "Tarefa salva";
    }

}
