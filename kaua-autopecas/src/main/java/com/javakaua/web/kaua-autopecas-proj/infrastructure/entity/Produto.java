package com.javamateus.web.atividade_cadastro.infrastructure.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "tb_produto")
@Entity
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "preco")
    private Double preco;

    @Column(name = "nome")
    private String nome;



    @Column(name = "quantidade")
    private Integer quantidade;

}
