package com.floresdecarbono.helpdesk.mappers;

import com.floresdecarbono.helpdesk.models.Usuario;
import com.floresdecarbono.helpdesk.models.dtos.UsuarioRequestDTO;
import com.floresdecarbono.helpdesk.models.dtos.UsuarioResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface UsuarioMapper {

    UsuarioMapper INSTANCE = Mappers.getMapper(UsuarioMapper.class);

    @Mapping(source = "roleTitle", target = "role")
    Usuario usuarioRequestDTOTOUsuario(UsuarioRequestDTO request);

    @Mapping(source = "role", target = "roleTitle")
    UsuarioResponseDTO usuarioToUsuarioResponseDTO(Usuario usuario);

    @Mapping(source = "role", target = "roleTitle")
    List<UsuarioResponseDTO> usuariosToUsuarioResponseDTOs(List<Usuario> list);

}
