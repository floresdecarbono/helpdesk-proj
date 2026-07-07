package com.floresdecarbono.helpdesk.repositories;

import com.floresdecarbono.helpdesk.models.Comentario;
import com.floresdecarbono.helpdesk.models.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ComentarioRepository extends JpaRepository<Comentario, UUID> {

    List<Comentario> findByTicketIdOrderByCreatedAtAsc(Long id);

}
