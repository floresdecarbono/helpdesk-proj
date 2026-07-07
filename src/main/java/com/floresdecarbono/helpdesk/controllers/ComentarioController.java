package com.floresdecarbono.helpdesk.controllers;

import com.floresdecarbono.helpdesk.models.Comentario;
import com.floresdecarbono.helpdesk.repositories.ComentarioRepository;
import com.floresdecarbono.helpdesk.services.ComentarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("tickets/{ticketId}/comentarios")
public class ComentarioController {

    private final ComentarioService service;

    public ComentarioController(ComentarioService service) {
        this.service = service;
    }

    @GetMapping
    ResponseEntity<List<Comentario>> index(@PathVariable Long ticketId) {
        return ResponseEntity.ok().body(service.index(ticketId));
    }


    @PostMapping("/{comentarioId}")
    ResponseEntity<Comentario> save(@PathVariable Long ticketId, @RequestBody Comentario comentario) {
        return ResponseEntity.status(201).body(service.comentar(ticketId, comentario));
    }

    @DeleteMapping("/{comentarioId}")
    ResponseEntity<Void> delete(@PathVariable UUID comentarioId) {
        service.delete(comentarioId);
        return ResponseEntity.noContent().build();
    }
}
