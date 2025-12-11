package com.javamateus.web.atividade_cadastro.dto;

import lombok.Data;

import java.util.List;
@Data
public class CompraRequestDTO {
    private Integer usuarioId;
    private List<Long> produtosIds;

}
