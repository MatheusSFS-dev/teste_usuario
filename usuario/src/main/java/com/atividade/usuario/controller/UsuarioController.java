package com.atividade.usuario.controller;

import com.atividade.usuario.business.UsuarioService;
import com.atividade.usuario.business.dto.UsuarioRecord;
import com.atividade.usuario.business.dto.UsuarioRequestDTO;
import com.atividade.usuario.business.dto.UsuarioResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService service;

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> salvaUsuario(@RequestBody UsuarioRequestDTO dto){
            return ResponseEntity.ok(service.salvaUsuario(dto));
    }

    @GetMapping("/{email}")
    public ResponseEntity<UsuarioResponseDTO> buscaUsuarioPorEmail(@PathVariable("email") String email){
        return ResponseEntity.ok(service.buscaUsuarioPorEmail(email));
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> buscaTodosUsuarios(){
        return ResponseEntity.ok(service.buscaTodosUsuarios());
    }


    @DeleteMapping
    public ResponseEntity<Void> deletaUsuario(@RequestParam("email") String email){
        service.deletaUsuarioPorEmail(email);
        return ResponseEntity.ok().build();
    }
}
