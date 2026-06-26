package com.floresdecarbono.helpdesk.models;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;

import java.time.Instant;
import java.util.UUID;

@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString


@Entity
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String action;

    @CreatedDate
    private Instant timestamp;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id",
                nullable = false, updatable = false)
    @CreatedBy
    private Usuario author;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_id",
                nullable = false, updatable = false)
    private Ticket ticket;

    public AuditLog(String action, Usuario author, Ticket ticket) {
        this.action = action;
        this.timestamp = Instant.now();
        this.author = author;
        this.ticket = ticket;
    }
}
