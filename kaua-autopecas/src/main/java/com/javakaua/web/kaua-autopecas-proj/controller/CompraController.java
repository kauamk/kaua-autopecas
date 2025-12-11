package com.javamateus.web.atividade_cadastro.controller;

import com.javamateus.web.atividade_cadastro.business.CompraService;
import com.javamateus.web.atividade_cadastro.dto.CompraRequestDTO;
import com.javamateus.web.atividade_cadastro.infrastructure.entity.Compra;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/compras")
@RequiredArgsConstructor
public class CompraController {

    private final CompraService compraService;

    @PostMapping
    public ResponseEntity<Compra> criarCompra(@RequestBody CompraRequestDTO dto){
        Compra novaCompra = compraService.criarCompraComDTO(dto);
        return ResponseEntity.ok(novaCompra);
    }

}