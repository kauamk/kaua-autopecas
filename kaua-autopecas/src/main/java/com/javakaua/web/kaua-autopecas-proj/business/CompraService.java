package com.javamateus.web.atividade_cadastro.business;

import com.javamateus.web.atividade_cadastro.dto.CompraRequestDTO;
import com.javamateus.web.atividade_cadastro.infrastructure.entity.Compra;
import com.javamateus.web.atividade_cadastro.infrastructure.entity.Produto;
import com.javamateus.web.atividade_cadastro.infrastructure.entity.Usuario;
import com.javamateus.web.atividade_cadastro.infrastructure.repository.CompraRepository;
import com.javamateus.web.atividade_cadastro.infrastructure.repository.ProdutoRepository;
import com.javamateus.web.atividade_cadastro.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CompraService {

    private final CompraRepository compraRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProdutoRepository produtoRepository;


    public Compra criarCompraComDTO(CompraRequestDTO dto){
        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId()).orElseThrow(()
                -> new RuntimeException("Usuario não encontrado"));

        List<Produto> produtos = produtoRepository.findAllById(dto.getProdutosIds());


        Compra compra = Compra.builder()
                .usuario(usuario)
                .produtos(produtos)
                .dataCompra(LocalDateTime.now())
                .valorTotal(calcularValorTotal(produtos))
                .build();

        return compraRepository.save(compra);
    }

    private Double calcularValorTotal(List<Produto> produtos) {
        return produtos.stream()
                .mapToDouble(p -> p.getPreco() != null? p.getPreco(): 0.0)
                .sum();
    }
}
