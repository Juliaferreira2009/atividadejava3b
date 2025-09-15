package com.exemplo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exemplo.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    List<Glicose> findByNome(String usuario);
    List<Glicose> findByNomeContaining(String parteDoNome);
}