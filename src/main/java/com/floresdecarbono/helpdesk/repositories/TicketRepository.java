package com.floresdecarbono.helpdesk.repositories;

import com.floresdecarbono.helpdesk.models.Ticket;
import com.floresdecarbono.helpdesk.models.Usuario;
import com.floresdecarbono.helpdesk.models.enums.TicketPrioridade;
import com.floresdecarbono.helpdesk.models.enums.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByStatus(TicketStatus status);
    List<Ticket> findByPrioridade(TicketPrioridade prioridade);

    List<Ticket> findBySolicitante(Usuario solicitante);
    List<Ticket> findByAtendente(Usuario atendente);
}
