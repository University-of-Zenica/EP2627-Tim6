package org.example.sumnjivenarudzbe.controller;

import org.example.sumnjivenarudzbe.dto.RezultatAnalizeDTO;
import org.example.sumnjivenarudzbe.model.Narudzba;
import org.example.sumnjivenarudzbe.model.Prodavnica;
import org.example.sumnjivenarudzbe.model.RezultatAnalize;
import org.example.sumnjivenarudzbe.service.AnalizaService;
import org.example.sumnjivenarudzbe.service.ProdavnicaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AnalizaController {
    private final AnalizaService service;
    private final ProdavnicaService prodavnicaService;

    public AnalizaController(AnalizaService service, ProdavnicaService prodavnicaService) {

        this.service = service;
        this.prodavnicaService = prodavnicaService;
    }

    @PostMapping("/api/narudzbe/analiza")
    public RezultatAnalizeDTO rezultatAnalize(@RequestBody Narudzba narudzba,
                                              @RequestHeader("X-API-KEY") String apiKljuc) {

        Prodavnica prodavnica = prodavnicaService.pronadjiPoApiKljucu(apiKljuc);

        narudzba.setProdavnica(prodavnica);

        RezultatAnalize rezultat = service.analizirajNarudzbu(narudzba);

        return new RezultatAnalizeDTO(
                narudzba.getNarudzbaId(),
                rezultat.isSumnjiva(),
                rezultat.getNivoRizika(),
                rezultat.getRazlog()
        );
    }
}
