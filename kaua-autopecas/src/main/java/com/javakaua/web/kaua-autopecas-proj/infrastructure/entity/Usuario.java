package com.javamateus.web.atividade_cadastro.infrastructure.entity;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.Date;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "tb_usuarios")
@Entity
@JsonPropertyOrder({"id", "cpf", "nome", "email", "dataNascimento", "telefone"})
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "cpf",unique = true)
    private String cpf;

    @Column(name = "nome")
    private String nome;

    @Column(name = "email")
    private String email;

    @Column(name = "dataNascimento")
    private Date dataNascimento;

    @Column(name = "telefone")
    private String telefone;
}
