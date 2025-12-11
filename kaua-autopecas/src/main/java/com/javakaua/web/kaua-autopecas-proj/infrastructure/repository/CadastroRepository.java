package com.javamateus.web.atividade_cadastro.infrastructure.repository;

import com.javamateus.web.atividade_cadastro.infrastructure.entity.Cadastro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Sozinho já faz o CRUD
public interface CadastroRepository extends JpaRepository<Cadastro, Long> {
}
