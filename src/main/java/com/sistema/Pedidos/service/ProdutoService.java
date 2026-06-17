package com.sistema.pedidos.service;

import com.sistema.pedidos.model.Produto;
import com.sistema.pedidos.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public List<Produto> listarTodos() { return produtoRepository.findAll(); }
    public Produto buscarPorId(Long id) { return produtoRepository.findById(id).orElse(null); }
    public Produto salvar(Produto produto) { return produtoRepository.save(produto); }
    
    public Produto atualizar(Long id, Produto atualizado) {
        Produto existente = buscarPorId(id);
        if (existente != null) {
            existente.setNome(atualizado.getNome());
            existente.setDescricao(atualizado.getDescricao());
            existente.setPreco(atualizado.getPreco());
            return produtoRepository.save(existente);
        }
        return null;
    }

    public boolean deletar(Long id) {
        if (produtoRepository.existsById(id)) {
            produtoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}