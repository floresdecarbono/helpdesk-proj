package com.floresdecarbono.helpdesk.models;

import com.floresdecarbono.helpdesk.models.enums.TicketPrioridade;
import com.floresdecarbono.helpdesk.models.enums.TicketStatus;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString

@Entity
@EntityListeners(AuditingEntityListener.class)
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String titulo;
    private String descricao;
    private TicketStatus status;
    private TicketPrioridade prioridade;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(insertable = false)
    private LocalDateTime updatedAt;
    private LocalDateTime deadline;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id",
                nullable = false, updatable = false)
    private Categoria categoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "solicitante_id", nullable = false)
    private Usuario solicitante;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "atendente_id")
    private Usuario atendente;


    public Ticket(String titulo, String descricao, String prioridade) {
        this.titulo = titulo;
        this.descricao = descricao;
        setStatus(TicketStatus.ABERTO);
        setPrioridade(prioridade);
    }

    public String getStatus() {
        return this.status != null ? this.status.getValue() : null;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
    }

    public void setStatus(String status) {
        this.status = TicketStatus.setValue(status);
    }

    public String getPrioridade() {
        return this.prioridade != null ? this.prioridade.getValue() : null;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = this.prioridade.setValue(prioridade);
    }

    public void setDeadline(Categoria categoria) {
        if (categoria != null) this.deadline = LocalDateTime.now().plusHours(categoria.getTempoDeResposta());
        else throw new IllegalArgumentException();
    }
}
