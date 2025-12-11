package com.javamateus.web.atividade_cadastro.infrastructure.repository;

import com.javamateus.web.atividade_cadastro.infrastructure.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
