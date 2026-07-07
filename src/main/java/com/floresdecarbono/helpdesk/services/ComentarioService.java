package com.floresdecarbono.helpdesk.services;

import com.floresdecarbono.helpdesk.models.Comentario;
import com.floresdecarbono.helpdesk.models.Ticket;
import com.floresdecarbono.helpdesk.models.Usuario;
import com.floresdecarbono.helpdesk.models.dtos.TicketRequestDTO;
import com.floresdecarbono.helpdesk.repositories.ComentarioRepository;
import com.floresdecarbono.helpdesk.repositories.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ComentarioService {

    private final ComentarioRepository comentarioRepository;
    private final TicketRepository ticketRepository;

    public ComentarioService(ComentarioRepository comentarioRepository, TicketRepository ticketRepository) {
        this.comentarioRepository = comentarioRepository;
        this.ticketRepository = ticketRepository;
    }

    public List<Comentario> index(Long ticketId) {
        return comentarioRepository
                .findByTicketIdOrderByCreatedAtAsc(ticketId);
    }


    public Comentario comentar(Long ticketId, Comentario comentario) {
        Usuario autenticado = UsuarioService.getAutenticado();
        if (autenticado != null) {
            comentario.setUsuario(autenticado);
            comentario.setTicket(ticketRepository.findById(ticketId)
                    .orElseThrow(() -> new IllegalArgumentException("Ticket de ID " + ticketId + " não existe.")));

            comentario = comentarioRepository.save(comentario);
        }

        return comentario;
    }

    public void delete(UUID id) {
        if (comentarioRepository.existsById(id)) comentarioRepository.deleteById(id);
        else throw new IllegalArgumentException("Comentário de ID " + id + " não existe.");
    }

}
