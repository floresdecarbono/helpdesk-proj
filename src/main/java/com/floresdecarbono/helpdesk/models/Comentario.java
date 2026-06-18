package com.floresdecarbono.helpdesk.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.time.Instant;

@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString

@Entity
public class Comentario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String mensagem;
    private Instant created_at;
    private Boolean interno;

    public Comentario(String mensagem, Instant created_at, Boolean interno) {
        this.mensagem = mensagem;
        this.created_at = Instant.now();
        this.interno = interno;
    }
}
