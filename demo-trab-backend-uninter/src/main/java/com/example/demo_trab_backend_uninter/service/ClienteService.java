package com.example.demo_trab_backend_uninter.service;

import com.example.demo_trab_backend_uninter.entity.Cliente;
import com.example.demo_trab_backend_uninter.exception.EntityNotFoundException;
import com.example.demo_trab_backend_uninter.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Transactional
    public Cliente criar(Cliente cliente) {
    	if (cliente.getClienteDesde() == null) {
            cliente.setClienteDesde(LocalDate.now(ZoneOffset.UTC));
        }
        return clienteRepository.save(cliente);
    }

    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente", id));
    }

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    @Transactional
    public void apagar(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new EntityNotFoundException("Cliente", id);
        }
        clienteRepository.deleteById(id);
    }
}
