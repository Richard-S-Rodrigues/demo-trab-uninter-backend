package com.example.demo_trab_backend_uninter.repository;

import com.example.demo_trab_backend_uninter.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
