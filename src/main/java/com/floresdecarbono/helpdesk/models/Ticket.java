package com.floresdecarbono.helpdesk.models;

import com.floresdecarbono.helpdesk.models.enums.TicketPrioridade;
import com.floresdecarbono.helpdesk.models.enums.TicketStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString


@Entity
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String titulo;
    private String descricao;
    private TicketStatus status;
    private TicketPrioridade prioridade;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "solicitante_id", nullable = false)
    private Usuario solicitante;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "atendente_id")
    private Usuario atendente;


    public Ticket(String titulo, String descricao, TicketStatus status, TicketPrioridade prioridade, LocalDateTime createdAt) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.status = TicketStatus.ABERTO;
        this.prioridade = prioridade;
        this.createdAt = LocalDateTime.now();
    }

    public String getStatus() {
        return this.status != null ? this.status.getValue() : null;
    }

    public void setStatus(String status) {
        this.status = this.status.setValue(status);
    }

    public String getPrioridade() {
        return this.prioridade != null ? this.prioridade.getValue() : null;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = this.prioridade.setValue(prioridade);
    }
}
