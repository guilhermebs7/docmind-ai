package br.com.contratos.controller;

import br.com.contratos.dto.request.LoginRequest;
import br.com.contratos.dto.request.RegistroRequest;
import br.com.contratos.dto.response.TokenResponse;
import br.com.contratos.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")

public class AuthController {
    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/registrar")
    @ResponseStatus(HttpStatus.CREATED)
    public TokenResponse registrar(@Valid @RequestBody RegistroRequest dados){
        return service.registrar(dados);
    }
    @PostMapping("/login")
    public TokenResponse login(@Valid @RequestBody LoginRequest dados){
        return service.login(dados);
    }

}
