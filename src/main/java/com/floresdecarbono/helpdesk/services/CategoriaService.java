package com.floresdecarbono.helpdesk.services;

import com.floresdecarbono.helpdesk.models.Categoria;
import com.floresdecarbono.helpdesk.repositories.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService  {

    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    public List<Categoria> index() {
        return repository.findAll();
    }

    public Categoria findOne(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Categoria de ID " + id + " não existe."));
    }

    public Categoria save(Categoria categoria) {
        return repository.save(categoria);
    }

    public Categoria update(Long id, Categoria categoria) {
        if (!repository.existsById(id)) return null;
        categoria.setId(id);
        return repository.save(categoria);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) throw new IllegalArgumentException();
        repository.deleteById(id);
    }


}
