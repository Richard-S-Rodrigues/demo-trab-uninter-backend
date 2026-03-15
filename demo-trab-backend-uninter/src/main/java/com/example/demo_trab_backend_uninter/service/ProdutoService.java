package com.example.demo_trab_backend_uninter.service;

import com.example.demo_trab_backend_uninter.entity.Produto;
import com.example.demo_trab_backend_uninter.exception.EntityNotFoundException;
import com.example.demo_trab_backend_uninter.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @Transactional
    public Produto criar(Produto produto) {
        return produtoRepository.save(produto);
    }

    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produto", id));
    }

    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    @Transactional
    public void apagar(Long id) {
        if (!produtoRepository.existsById(id)) {
            throw new EntityNotFoundException("Produto", id);
        }
        produtoRepository.deleteById(id);
    }
}
