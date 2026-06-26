package com.floresdecarbono.helpdesk.models;

import jakarta.persistence.*;
import com.floresdecarbono.helpdesk.models.enums.Cargo;
import lombok.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;


@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
@Data

@Entity
public class Usuario implements UserDetails {

    private static final Logger logger = LoggerFactory.getLogger(Usuario.class);

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String email;
    private String password;
    @Enumerated(EnumType.STRING)
    private Cargo role;
    private boolean active;
    private LocalDateTime createdAt;


    public Usuario(String email, String password, Cargo role) {
        this.email = email;
        this.password = password;
        this.role = role;
        this.active = true;
        this.createdAt = LocalDateTime.now();
    }

    public Usuario(String email, String password, String role) {
        this.email = email;
        this.password = password;
        setRole(role);
        this.active = true;
        this.createdAt = LocalDateTime.now();
    }

    public String getRole() {
        return this.role != null ? this.role.getValue() : null;
    }

    public void setRole(String role) {
        logger.info("Setando cargo {} no construtor", role);
        this.role = Cargo.setValue(role);
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (this.role == Cargo.ADMIN) return List.of(new SimpleGrantedAuthority("ROLE_ADMIN"),
                new SimpleGrantedAuthority("ROLE_ATENDENTE"),
                new SimpleGrantedAuthority("ROLE_SOLICITANTE"));
        else if (this.role == Cargo.ATENDENTE) return List.of(new SimpleGrantedAuthority("ROLE_ATENDENTE"));
        else return List.of(new SimpleGrantedAuthority("ROLE_SOLICITANTE"));
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }
}
