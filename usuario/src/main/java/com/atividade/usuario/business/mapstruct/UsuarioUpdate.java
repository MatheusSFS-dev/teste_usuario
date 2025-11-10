package com.atividade.usuario.business.mapstruct;

import com.atividade.usuario.business.dto.UsuarioRequestDTO;
import com.atividade.usuario.infrastructure.entities.UsuarioEntity;
import org.mapstruct.*;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UsuarioUpdate {

    void updateUsuario(UsuarioRequestDTO dto, @MappingTarget UsuarioEntity entity);

}