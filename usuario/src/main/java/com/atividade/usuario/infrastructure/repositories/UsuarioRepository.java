package com.atividade.usuario.infrastructure.repositories;

import com.atividade.usuario.business.UsuarioService;
import com.atividade.usuario.infrastructure.entities.UsuarioEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository  extends JpaRepository<UsuarioEntity, Long>{

    UsuarioEntity findByEmail(String email);

    @Transactional
    void deleteByEmail (String email);
}