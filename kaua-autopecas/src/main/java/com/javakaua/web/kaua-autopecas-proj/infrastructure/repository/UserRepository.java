package com.javamateus.web.atividade_cadastro.infrastructure.repository;

import com.javamateus.web.atividade_cadastro.infrastructure.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}

