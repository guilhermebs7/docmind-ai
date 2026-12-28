package br.com.contratos.controller;

import br.com.contratos.dto.response.PerfilResponse;
import br.com.contratos.service.UsuarioService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }
    @GetMapping("/api/me")
    public PerfilResponse me(@AuthenticationPrincipal Jwt jwt){
        return service.perfil(Long.valueOf(jwt.getSubject()));
    }

}
