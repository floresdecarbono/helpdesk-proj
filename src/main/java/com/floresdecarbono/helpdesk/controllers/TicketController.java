package com.floresdecarbono.helpdesk.controllers;

import com.floresdecarbono.helpdesk.models.Ticket;
import com.floresdecarbono.helpdesk.services.TicketService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("tickets")
public class TicketController {

    private static final Logger logger = LoggerFactory.getLogger(TicketController.class);
    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = service;
    }

    @GetMapping
    ResponseEntity<List<Ticket>> index() {
        return ResponseEntity.ok().body(service.index());
    }

    @GetMapping("/{id}")
    ResponseEntity<Ticket> get(@PathVariable Long id) {
        return ResponseEntity.ok().body(service.findOne(id));
    }

    @GetMapping("/status/{status}")
    ResponseEntity<List<Ticket>> getByStatus(@PathVariable String status) {
        return ResponseEntity.ok().body(service.findByStatus(status));
    }

    @GetMapping("/prioridade/{prioridade}")
    ResponseEntity<List<Ticket>> getByPrioridade(@PathVariable String prioridade) {
        return ResponseEntity.ok().body(service.findByPrioridade(prioridade));
    }

    @GetMapping("/solicitante/{id}")
    ResponseEntity<List<Ticket>> getBySolicitante(@PathVariable Long id) {
        return ResponseEntity.ok().body(service.findBySolicitante(id));
    }

    @GetMapping("/atendente/{id}")
    ResponseEntity<List<Ticket>> getByAtendente(@PathVariable Long id) {
        return ResponseEntity.ok().body(service.findByAtendente(id));
    }

    @PostMapping
    ResponseEntity<Ticket> save(@RequestBody Ticket ticket) {
        System.out.println("ENTROU NO CONTROLLER :D");

        logger.info("Salvando ticket na base de dados");
        return ResponseEntity.status(201).body(service.abrirTicket(ticket));
    }

    @PostMapping("/{id}")
    ResponseEntity<Ticket> atenderTicket(@PathVariable Long id) {
        Ticket ticket = service.atenderTicket(id);

        if (ticket == null) return ResponseEntity.badRequest().build();
        return ResponseEntity.status(201).body(ticket);
    }

    @PutMapping("/{id}")
    ResponseEntity<Ticket> atualizarStatus(@PathVariable Long id, @RequestBody String status) {
        Ticket ticket = service.atualizarStatus(id, status);

        if (ticket == null) return ResponseEntity.badRequest().build();
        return ResponseEntity.status(201).body(ticket);
    }

    @PutMapping()
    ResponseEntity<Ticket> update(@RequestBody Ticket novoTicket) {
        logger.info("Atualizando ticket na base de dados");
        return ResponseEntity.status(201).body(service.update(novoTicket));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@PathVariable Long id) {
        logger.info("Deletando ticket na base de dados");
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
