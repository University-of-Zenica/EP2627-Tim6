package org.example.sumnjivenarudzbe.controller;

import org.example.sumnjivenarudzbe.dto.Registracija;
import org.example.sumnjivenarudzbe.service.ProdavnicaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
