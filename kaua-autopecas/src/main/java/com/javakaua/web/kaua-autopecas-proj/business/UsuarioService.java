package com.javamateus.web.atividade_cadastro.business;

import com.javamateus.web.atividade_cadastro.infrastructure.entity.Usuario;
import com.javamateus.web.atividade_cadastro.infrastructure.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository){
        this.repository = repository;
    }

    public void salvarUsuario(Usuario usuario){
        repository.saveAndFlush(usuario);
    }

    public Usuario buscarUsuarioPorCpf(String cpf){
        return repository.findByCpf(cpf).orElseThrow(
                () -> new RuntimeException("Cpf não encontrado")
        );
    }

    public void deletarUsuarioPorCpf(String cpf){
        repository.deleteByCpf(cpf);
    }

    public void atualizarUsuarioPorCpf(String cpf, Usuario usuario){
        Usuario usuarioEntity = repository.findByCpf(cpf).orElseThrow(() -> new RuntimeException("Usuario não encontrado"));

        if (usuarioEntity.getNome() != null){
            usuarioEntity.setNome(usuario.getNome());
        }
        if (usuarioEntity.getEmail() != null){
            usuarioEntity.setEmail(usuario.getEmail());
        }
        if (usuarioEntity.getDataNascimento() != null){
            usuarioEntity.setDataNascimento(usuario.getDataNascimento());
        }
        if (usuarioEntity.getTelefone() != null){
            usuarioEntity.setTelefone(usuario.getTelefone());
        }

        repository.save(usuarioEntity);
    }

    public List<Usuario> listarTodos(){
        return repository.findAll();
    }

}
