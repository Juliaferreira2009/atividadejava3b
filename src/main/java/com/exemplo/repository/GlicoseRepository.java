package com.exemplo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exemplo.model.Glicose;

public interface GlicoseRepository extends JpaRepository<Glicose, Long> {
    List<Glicose> findByNome(String usuario);
    List<Glicose> findByNomeContaining(String parteDoNome);
}