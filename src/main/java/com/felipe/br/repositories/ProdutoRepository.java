package com.felipe.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.felipe.br.entities.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
