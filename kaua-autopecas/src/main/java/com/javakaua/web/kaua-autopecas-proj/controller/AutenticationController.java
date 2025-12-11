package com.javamateus.web.atividade_cadastro.controller;

import com.javamateus.web.atividade_cadastro.dto.RegisterDTO;
import com.javamateus.web.atividade_cadastro.infrastructure.entity.User;
import com.javamateus.web.atividade_cadastro.infrastructure.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AutenticationController {

   private final AuthenticationManager authenticationManager;

    private final UserRepository repository;

    private final PasswordEncoder passwordEncoder;

    public AutenticationController(AuthenticationManager authenticationManager, UserRepository repository, PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid RegisterDTO data){
        if (this.repository.findByUsername(data.login()) !=null){
            return ResponseEntity.badRequest().body("Falha no registro: verifique os dados fornecidos.");
        }

        // ✅ USO CORRIGIDO: Usa o objeto injetado (passwordEncoder)
        String encryptedPassword = this.passwordEncoder.encode(data.password());

        User newUser = new User(data.login(), encryptedPassword, data.role());

        this.repository.save(newUser);
        return ResponseEntity.ok("usuario registrado com sucesso");
    }
}