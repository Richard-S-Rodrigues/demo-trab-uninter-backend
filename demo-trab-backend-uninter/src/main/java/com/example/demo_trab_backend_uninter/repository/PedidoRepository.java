package com.example.demo_trab_backend_uninter.repository;

import com.example.demo_trab_backend_uninter.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
