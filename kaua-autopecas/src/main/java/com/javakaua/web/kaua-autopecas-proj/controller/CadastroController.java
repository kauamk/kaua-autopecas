package com.javamateus.web.atividade_cadastro.controller;

import com.javamateus.web.atividade_cadastro.business.CadastroService;
import com.javamateus.web.atividade_cadastro.infrastructure.entity.Cadastro;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cadastro")

public class CadastroController {

    private final CadastroService cadastroService;

    public CadastroController(CadastroService cadastroService) {
        this.cadastroService = cadastroService;
    }

    @PostMapping // Chamando um outro método para printar no postman
    public ResponseEntity<Cadastro> salvar(@RequestBody Cadastro cadastro){
        Cadastro salvo = cadastroService.salvar(cadastro);
        return ResponseEntity.ok(salvo);
    }

    @GetMapping
    public ResponseEntity<List<Cadastro>> listarTodos(){
        List<Cadastro> lista = cadastroService.listarTodos();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/add")
    public String addCadastro(@RequestParam String nome, @RequestParam Integer idade){
        Cadastro c = new Cadastro();
        c.setNome(nome);
        c.setIdade(idade);
        cadastroService.salvar(c);
        return "Cadastro salvo: "+ c.getNome() + ", idade: "+ c.getIdade();
    }
}
