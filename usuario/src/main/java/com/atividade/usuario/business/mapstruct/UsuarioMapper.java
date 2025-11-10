package com.atividade.usuario.business.mapstruct;

import com.atividade.usuario.business.dto.UsuarioRecord;
import com.atividade.usuario.business.dto.UsuarioRequestDTO;
import com.atividade.usuario.business.dto.UsuarioResponseDTO;
import com.atividade.usuario.infrastructure.entities.UsuarioEntity;
import com.atividade.usuario.infrastructure.repositories.UsuarioRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    @Mapping(target = "id", ignore = true)
    UsuarioEntity paraUsuarioEntity(UsuarioRequestDTO dto);

    UsuarioResponseDTO paraResponseDTO(UsuarioEntity entity);

    List<UsuarioResponseDTO> paraListaUsuarioResponseDTO(List<UsuarioEntity> lista);

    UsuarioRecord paraUsuarioRecord (UsuarioEntity entity);

}
