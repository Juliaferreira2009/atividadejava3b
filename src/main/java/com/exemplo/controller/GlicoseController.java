package com.exemplo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exemplo.model.Glicose;
import com.exemplo.repository.GlicoseRepository;

@RestController
@RequestMapping("/glicose")
public class GlicoseController {

    private final GlicoseRepository repository;

    public GlicoseController(GlicoseRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Glicose criar(@RequestBody Glicose Glicose) {
        return repository.save(Glicose);
    }

    @GetMapping
    public List<Glicose> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Glicose buscar(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Glicose atualizar(@PathVariable Long id, @RequestBody Glicose novoGlicose) {
        return repository.findById(id).map(glicose -> {
            glicose.setUsuario(novoGlicose.getUsuario());
            glicose.setGlicose(novoGlicose.getGlicose());
            return repository.save(glicose);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        repository.deleteById(id);
    }
}