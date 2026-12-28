package br.com.contratos.controller;

import br.com.contratos.dto.response.StatusReponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatusController {

    @GetMapping("/api/status")
    public StatusReponse status(){
        return new StatusReponse("ok");
    }
}
