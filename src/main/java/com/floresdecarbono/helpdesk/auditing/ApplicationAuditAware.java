package com.floresdecarbono.helpdesk.auditing;

import com.floresdecarbono.helpdesk.models.Usuario;
import org.apache.catalina.User;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

public class ApplicationAuditAware implements AuditorAware<String> {

    @Override
    public Optional<String> getCurrentAuditor() {
        Authentication authentication = SecurityContextHolder
                .getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            return Optional.empty();
        }

        Usuario userPrincipal = (Usuario) authentication.getPrincipal();
        return Optional.ofNullable(userPrincipal.getUsername());
    }
}
