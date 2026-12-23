package org.example.sumnjivenarudzbe.controller;

import org.example.sumnjivenarudzbe.dto.NarudzbaPorukaDTO;
import org.example.sumnjivenarudzbe.dto.RezultatAnalizeDTO;
import org.example.sumnjivenarudzbe.kafka.NarudzbaProducer;
import org.example.sumnjivenarudzbe.model.Narudzba;
import org.example.sumnjivenarudzbe.model.Prodavnica;
import org.example.sumnjivenarudzbe.service.ProdavnicaService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

@RestController
public class AnalizaController {

    private final ProdavnicaService prodavnicaService;
    private final NarudzbaProducer producer;

    public AnalizaController(ProdavnicaService prodavnicaService,
                             NarudzbaProducer producer) {
        this.prodavnicaService = prodavnicaService;
        this.producer = producer;
    }

    @PostMapping("/api/narudzbe/analiza")
    public RezultatAnalizeDTO rezultatAnalize(
            @RequestBody Narudzba narudzba,
            @RequestHeader("X-API-KEY") String apiKljuc) {

        Prodavnica prodavnica = prodavnicaService.pronadjiPoApiKljucu(apiKljuc);

        String correlationId = UUID.randomUUID().toString();

        CompletableFuture<RezultatAnalizeDTO> odgovor = producer.registrujZahtjev(correlationId);

        NarudzbaPorukaDTO poruka = new NarudzbaPorukaDTO(
                narudzba.getNarudzbaId(),
                narudzba.getKupacId(),
                narudzba.getCijena(),
                narudzba.getNacinPlacanja(),
                prodavnica.getId(),
                correlationId,
                narudzba.getPonasanjeKupca()
        );

        producer.posaljiNarudzbu(poruka);

        try {
            return odgovor.get(30, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            producer.otkaziZahtjev(correlationId);
            Thread.currentThread().interrupt();
            throw new RuntimeException("Zahtjev je prekinut.");

        } catch (ExecutionException | TimeoutException e) {
            producer.otkaziZahtjev(correlationId);
            throw new RuntimeException("Analiza nije uspješno završena.", e);
        }
    }
}