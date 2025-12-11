package com.javamateus.web.atividade_cadastro.business;

import com.javamateus.web.atividade_cadastro.infrastructure.entity.Cadastro;
import com.javamateus.web.atividade_cadastro.infrastructure.repository.CadastroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CadastroService {

    private final CadastroRepository repository;

    public CadastroService(CadastroRepository repository) {
        this.repository = repository;
    }

    // Método de salvar
    public Cadastro salvar(Cadastro cadastro) {
        return repository.save(cadastro);
    }

    // Método de trazer o banco
    public List<Cadastro> listarTodos(){
        return repository.findAll();
    }
}