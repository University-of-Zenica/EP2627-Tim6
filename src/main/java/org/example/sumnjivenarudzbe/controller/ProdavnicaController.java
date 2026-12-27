package org.example.sumnjivenarudzbe.controller;

import org.example.sumnjivenarudzbe.dto.NarudzbaDetaljiDTO;
import org.springframework.security.core.Authentication;
import org.example.sumnjivenarudzbe.dto.NarudzbaPregledDTO;
import org.example.sumnjivenarudzbe.dto.Registracija;
import org.example.sumnjivenarudzbe.repository.ProdavnicaRepository;
import org.example.sumnjivenarudzbe.repository.RezultatAnalizeRepository;
import org.example.sumnjivenarudzbe.service.ProdavnicaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prodavnice")
public class ProdavnicaController {
    private final ProdavnicaService service;
    private final ProdavnicaRepository prodavnicaRepo;
    private final RezultatAnalizeRepository rezultatRepo;

    public ProdavnicaController(ProdavnicaService service, ProdavnicaRepository prodavnicaRepo,
                                RezultatAnalizeRepository rezultatRepo) {
        this.service = service;
        this.prodavnicaRepo = prodavnicaRepo;
        this.rezultatRepo = rezultatRepo;
    }

    @PostMapping("/registracija")
    public String registracija(@RequestBody Registracija registracija){
        return service.registrujProdavnicu(registracija);
    }

    @GetMapping("/narudzbe")
    public List<NarudzbaPregledDTO> pregledNarudzbi(Authentication authentication){

        String email = authentication.getName();

        var prodavnica = prodavnicaRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Prodavnica nije pronađena."));

        return rezultatRepo.findAll()
                .stream()
                .filter(r -> r.getNarudzba().getProdavnica().getId().equals(prodavnica.getId()))
                .map(r -> new NarudzbaPregledDTO(
                        r.getNarudzba().getNarudzbaId(),
                        null,
                        r.getNivoRizika()
                )).toList();
    }

    @GetMapping("/narudzbe/{narudzbaId}")
    public NarudzbaDetaljiDTO detaljiNarudzbe(@PathVariable String narudzbaId,
                                              Authentication authentication){

        String email = authentication.getName();

        var prodavnica = prodavnicaRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Prodavnica nije pronađena."));

        var rezultat = rezultatRepo.findByNarudzba_NarudzbaId(narudzbaId)
                .orElseThrow(() -> new RuntimeException("Narudžba nije pronađena."));

        var narudzba = rezultat.getNarudzba();

        if(!narudzba.getProdavnica().getId().equals(prodavnica.getId())){
            throw new RuntimeException("Narudžba nije pronađena.");
        }

        return new NarudzbaDetaljiDTO(
                narudzba.getNarudzbaId(),
                narudzba.getKupacId(),
                narudzba.getCijena(),
                narudzba.getNacinPlacanja(),
                null,
                rezultat.isSumnjiva(),
                rezultat.getNivoRizika(),
                rezultat.getRazlog()
        );
    }
}
