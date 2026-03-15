package com.example.demo_trab_backend_uninter.service;

import com.example.demo_trab_backend_uninter.entity.Cliente;
import com.example.demo_trab_backend_uninter.entity.Pedido;
import com.example.demo_trab_backend_uninter.entity.Produto;
import com.example.demo_trab_backend_uninter.exception.EntityNotFoundException;
import com.example.demo_trab_backend_uninter.repository.PedidoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteService clienteService;
    private final ProdutoService produtoService;

    public PedidoService(PedidoRepository pedidoRepository,
                         ClienteService clienteService,
                         ProdutoService produtoService) {
        this.pedidoRepository = pedidoRepository;
        this.clienteService = clienteService;
        this.produtoService = produtoService;
    }

    @Transactional
    public Pedido criar(Long clienteId, Long produtoId, Integer quantidade) {
        Cliente cliente = clienteService.buscarPorId(clienteId);
        Produto produto = produtoService.buscarPorId(produtoId);
        if (Boolean.FALSE.equals(produto.getEstoque())) {
            throw new IllegalStateException("Produto não está em estoque: " + produto.getNome());
        }
        Pedido pedido = new Pedido(cliente, produto, quantidade);
        return pedidoRepository.save(pedido);
    }

    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Pedido", id));
    }

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    @Transactional
    public void apagar(Long id) {
        if (!pedidoRepository.existsById(id)) {
            throw new EntityNotFoundException("Pedido", id);
        }
        pedidoRepository.deleteById(id);
    }
}
