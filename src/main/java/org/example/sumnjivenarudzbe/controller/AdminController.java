package org.example.sumnjivenarudzbe.controller;

import org.example.sumnjivenarudzbe.dto.NarudzbaDetaljiDTO;
import org.example.sumnjivenarudzbe.dto.NarudzbaPregledDTO;
import org.example.sumnjivenarudzbe.dto.ProdavnicaPregledDTO;
import org.example.sumnjivenarudzbe.repository.NarudzbaRepository;
import org.example.sumnjivenarudzbe.repository.ProdavnicaRepository;
import org.example.sumnjivenarudzbe.repository.RezultatAnalizeRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final ProdavnicaRepository prodavnicaRepo;
    private final RezultatAnalizeRepository rezultatRepo;
    private final NarudzbaRepository narudzbaRepo;

    public AdminController(ProdavnicaRepository prodavnicaRepo, RezultatAnalizeRepository rezultatRepo,
                           NarudzbaRepository narudzbaRepo) {
        this.prodavnicaRepo = prodavnicaRepo;
        this.rezultatRepo = rezultatRepo;
        this.narudzbaRepo = narudzbaRepo;
    }

    @GetMapping("/prodavnice")
    public List<ProdavnicaPregledDTO> pregledProdavnica(){
        return prodavnicaRepo.findAll()
                .stream()
                .map(prodavnica -> new ProdavnicaPregledDTO(
                        prodavnica.getId(),
                        prodavnica.getNaziv(),
                        prodavnica.getEmail()
                )).toList();
    }

    @GetMapping("/narudzbe")
    public List<NarudzbaPregledDTO> pregledNarudzbi(){
        return rezultatRepo.findAll()
                .stream()
                .map(narudzba -> new NarudzbaPregledDTO(
                        narudzba.getNarudzba().getNarudzbaId(),
                        narudzba.getNarudzba().getProdavnica().getNaziv(),
                        narudzba.getNivoRizika()
                )).toList();
    }

    @GetMapping("/narudzbe/{narudzbaId}")
    public NarudzbaDetaljiDTO detaljiNarudzbe(@PathVariable String narudzbaId){

        var narudzba = narudzbaRepo.findById(narudzbaId)
                .orElseThrow(() -> new RuntimeException("Narudžba nije pronađena."));

        var rezultat = rezultatRepo.findByNarudzba_NarudzbaId(narudzbaId)
                .orElseThrow(() -> new RuntimeException("Rezultat analize nije pronađen."));

        return new NarudzbaDetaljiDTO(
                narudzba.getNarudzbaId(),
                narudzba.getKupacId(),
                narudzba.getCijena(),
                narudzba.getNacinPlacanja(),
                narudzba.getProdavnica().getNaziv(),
                rezultat.isSumnjiva(),
                rezultat.getNivoRizika(),
                rezultat.getRazlog()
        );
    }
}
