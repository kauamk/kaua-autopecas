package com.javamateus.web.atividade_cadastro.infrastructure.repository;

import com.javamateus.web.atividade_cadastro.infrastructure.entity.Compra;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompraRepository extends JpaRepository<Compra, Long> {
}
