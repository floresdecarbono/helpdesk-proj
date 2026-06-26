package com.floresdecarbono.helpdesk.controllers;

import com.floresdecarbono.helpdesk.models.dtos.UsuarioRequestDTO;
import com.floresdecarbono.helpdesk.models.dtos.UsuarioResponseDTO;
import com.floresdecarbono.helpdesk.services.UsuarioService;
import com.floresdecarbono.helpdesk.models.Usuario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("usuarios")
public class UsuarioController {

    private static final Logger logger = LoggerFactory.getLogger(UsuarioController.class);
    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping
    ResponseEntity<List<UsuarioResponseDTO>> index() {
        return ResponseEntity.ok().body(service.index());
    }

    @GetMapping("/{id}")
    ResponseEntity<UsuarioResponseDTO> get(@PathVariable Long id) {
        return ResponseEntity.ok().body(service.findOne(id));
    }

    @PostMapping
    ResponseEntity<UsuarioResponseDTO> save(@RequestBody UsuarioRequestDTO request) {
        logger.info("Salvando usuário na base de dados");

        return ResponseEntity.status(201).body(service.save(request));
    }

    @PutMapping("/{id}")
    ResponseEntity<UsuarioResponseDTO> update(@PathVariable Long id, @RequestBody UsuarioRequestDTO request) {
        logger.info("Atualizando usuário na base de dados");

        return ResponseEntity.status(201).body(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@PathVariable Long id) {
        logger.info("Deletando usuário na base de dados");

        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
