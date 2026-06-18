package com.floresdecarbono.helpdesk.services;

import com.floresdecarbono.helpdesk.repositories.UsuarioRepository;
import com.floresdecarbono.helpdesk.models.Usuario;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<Usuario> index() {
        return repository.findAll();
    }

    public Usuario findOne(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário de ID " + id + " não existe."));
    }

    public Usuario save(Usuario usuario) {
        return repository.save(usuario);
    }

    public Usuario update(Usuario novoUsuario) {
        try {
            if (!repository.existsById(novoUsuario.getId())) {
                throw new IllegalArgumentException();
            }
        } catch (Exception err) {
            System.err.println("Usuário de ID " + novoUsuario.getId() + " não existe: " + err.getMessage());
        }

        return repository.save(novoUsuario);
    }

    public void delete(Long id) {
        try {
            if (repository.existsById(id)) {
                repository.deleteById(id);
            } else {
                throw new IllegalArgumentException();
            }
        } catch (Exception err) {
            System.err.println("Usuário de ID" + id + " não existe: " + err.getMessage());
        }
    }

}
