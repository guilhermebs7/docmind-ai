package br.com.contratos.comum;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatusController {

    public record Status(String status) {}

    @GetMapping("/api/status")
    public Status status() {
        return new Status("ok");
    }
}
