package com.floresdecarbono.helpdesk.services;

import com.floresdecarbono.helpdesk.models.Ticket;
import com.floresdecarbono.helpdesk.models.Usuario;
import com.floresdecarbono.helpdesk.models.enums.Cargo;
import com.floresdecarbono.helpdesk.models.enums.TicketPrioridade;
import com.floresdecarbono.helpdesk.models.enums.TicketStatus;
import com.floresdecarbono.helpdesk.repositories.TicketRepository;
import com.floresdecarbono.helpdesk.repositories.UsuarioRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UsuarioRepository usuarioRepository;

    public TicketService(TicketRepository repository, UsuarioRepository usuarioRepository) {
        this.ticketRepository = repository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<Ticket> index() {
        return ticketRepository.findAll();
    }

    public Ticket findOne(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ticket de ID " + id + " não existe."));
    }

    public List<Ticket> findByStatus(String status) {
        TicketStatus enumStatus = TicketStatus.setValue(status);
        return ticketRepository.findByStatus(enumStatus);
    }

    public List<Ticket> findByPrioridade(String prioridade) {
        TicketPrioridade enumPrioridade = TicketPrioridade.setValue(prioridade);
        return ticketRepository.findByPrioridade(enumPrioridade);
    }

    public List<Ticket> findBySolicitante(Long id) {
        Usuario solicitante = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não existe."));

        return ticketRepository.findBySolicitante(solicitante);
    }

    public List<Ticket> findByAtendente(Long id) {
        Usuario atendente = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não existe."));

        return ticketRepository.findByAtendente(atendente);
    }

    public Ticket abrirTicket(Ticket ticket) {
        Usuario autenticado = getAutenticado();
        System.out.println("ID do usuário: " + autenticado.getId() + ", cargo: " + autenticado.getRole());


        if (autenticado.getRole().equals(Cargo.SOLICITANTE.getValue())) {
            ticket.setSolicitante(autenticado);
            return ticketRepository.save(ticket);
        }
        throw new IllegalArgumentException("Não é possível abrir um chamado sem um usuário autenticado.");
    }

    public Ticket atenderTicket(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ticket de ID " + id + " não existe."));
        Usuario autenticado = getAutenticado();
         System.out.println("ID do usuário: " + autenticado.getId());

        if (autenticado.getRole().equals(Cargo.ATENDENTE.getValue())) {
            ticket.setAtendente(autenticado);
            ticket.setStatus("em atendimento");
        }
        else return null;

        return ticket;
    }

    public Ticket atualizarStatus(Long id, String status) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ticket de ID " + id + " não existe."));
        Usuario autenticado = getAutenticado();

        if (autenticado.getRole().equals(Cargo.ATENDENTE.getValue())) {
            System.out.println(status);
            ticket.setStatus(status);
        } else return null;

        return ticket;
    }

    public Ticket update(Ticket novoTicket) {
        if (!ticketRepository.existsById(novoTicket.getId())) {
            throw new IllegalArgumentException();
        }
        return ticketRepository.save(novoTicket);
    }


    public void delete(Long id) {
        if (ticketRepository.existsById(id)) ticketRepository.deleteById(id);
    }

    protected Usuario getAutenticado() {
        return (Usuario) Objects.requireNonNull(SecurityContextHolder
                .getContext().getAuthentication())
                .getPrincipal();
    }

}
