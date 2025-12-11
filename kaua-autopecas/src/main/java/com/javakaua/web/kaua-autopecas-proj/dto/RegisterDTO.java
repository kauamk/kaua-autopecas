package com.javamateus.web.atividade_cadastro.dto;

import com.javamateus.web.atividade_cadastro.infrastructure.role.UserRole;

public record RegisterDTO (String login, String password, UserRole role){
}
