package com.javamateus.web.atividade_cadastro.business;

import com.javamateus.web.atividade_cadastro.infrastructure.entity.Produto;
import com.javamateus.web.atividade_cadastro.infrastructure.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository repository;
    public void salvarProduto(Produto produto) {
        repository.save(produto);
    }
    public Produto buscarProdutoPorId(Long id){
        return repository.findById(id).orElseThrow(
                () -> new RuntimeException("Produto não encontrado"));
    }

    public List<Produto> listarTodos(){
        return repository.findAll();
    }

    public void deletarProdutoPorId(Long id){
        repository.deleteById(id);
    }
    public Produto atualizarProdutoPorNome(Long id, Produto novoProduto){
        Produto existente = repository.findById(id).orElseThrow(() -> new RuntimeException("Item não encontrado com id: "+id));

        existente.setNome(novoProduto.getNome());
        existente.setPreco(novoProduto.getPreco());
        existente.setQuantidade(novoProduto.getQuantidade());

        return repository.saveAndFlush(existente);
    }

}
