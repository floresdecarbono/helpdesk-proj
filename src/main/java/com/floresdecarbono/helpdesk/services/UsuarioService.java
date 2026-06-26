package com.floresdecarbono.helpdesk.services;

import com.floresdecarbono.helpdesk.mappers.UsuarioMapper;
import com.floresdecarbono.helpdesk.models.dtos.UsuarioRequestDTO;
import com.floresdecarbono.helpdesk.models.dtos.UsuarioResponseDTO;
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

    public List<UsuarioResponseDTO> index() {
        return UsuarioMapper.INSTANCE
                .usuariosToUsuarioResponseDTOs(repository.findAll());
    }

    public UsuarioResponseDTO findOne(Long id) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário de ID " + id + " não existe."));

        return UsuarioMapper.INSTANCE
                .usuarioToUsuarioResponseDTO(usuario);
    }

    public UsuarioResponseDTO save(UsuarioRequestDTO request) {
        Usuario usuario = UsuarioMapper.INSTANCE.usuarioRequestDTOTOUsuario(request);
        repository.save(usuario);

        return UsuarioMapper.INSTANCE.
                usuarioToUsuarioResponseDTO(usuario);
    }

    public UsuarioResponseDTO update(Long id, UsuarioRequestDTO request) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException();
        }

        Usuario usuario = UsuarioMapper.INSTANCE.usuarioRequestDTOTOUsuario(request);
        usuario.setId(id);
        repository.save(usuario);

        return UsuarioMapper.INSTANCE.usuarioToUsuarioResponseDTO(usuario);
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
