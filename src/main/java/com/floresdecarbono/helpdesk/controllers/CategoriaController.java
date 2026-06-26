package com.floresdecarbono.helpdesk.controllers;

import com.floresdecarbono.helpdesk.models.Categoria;
import com.floresdecarbono.helpdesk.services.CategoriaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("categorias")
public class CategoriaController {

    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Categoria>> index() {
        return ResponseEntity.ok().body(service.index());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Categoria> findOne( @PathVariable Long id) {
        var cat = service.findOne(id);

        if (cat == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok().body(cat);
    }

    @PostMapping
    public ResponseEntity<Categoria> save(@RequestBody Categoria categoria) {
        System.out.println("Entrou no controller!");

        return ResponseEntity.ok().body(service.save(categoria));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Categoria> update(@PathVariable Long id, @RequestBody Categoria categoria) {
        var cat = service.update(id, categoria);

        if (cat == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok().body(cat);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
