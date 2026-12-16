package org.example.sumnjivenarudzbe.controller;

import org.example.sumnjivenarudzbe.dto.Login;
import org.example.sumnjivenarudzbe.dto.Registracija;
import org.example.sumnjivenarudzbe.service.ProdavnicaService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/prodavnice")
public class ProdavnicaController {
    private final ProdavnicaService service;

    public ProdavnicaController(ProdavnicaService service) {
        this.service = service;
    }

    @PostMapping("/registracija")
    public String registracija(@RequestBody Registracija registracija){
        return service.registrujProdavnicu(registracija);
    }
    @PostMapping("/login")
    public String login(@RequestBody Login login){
        if(service.provjeriLogin(login)){
            return "Uspješna prijava!";
        }
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Pogrešan e-mail ili lozinka");
    }
}
