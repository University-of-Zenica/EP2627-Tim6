package org.example.sumnjivenarudzbe.kafka;

import org.example.sumnjivenarudzbe.dto.NarudzbaPorukaDTO;
import org.example.sumnjivenarudzbe.dto.RezultatAnalizeDTO;
import org.example.sumnjivenarudzbe.model.Narudzba;
import org.example.sumnjivenarudzbe.model.Prodavnica;
import org.example.sumnjivenarudzbe.model.RezultatAnalize;
import org.example.sumnjivenarudzbe.repository.ProdavnicaRepository;
import org.example.sumnjivenarudzbe.service.AnalizaService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NarudzbaConsumer {

    private final ProdavnicaRepository prodavnicaRepository;
    private final AnalizaService analizaService;
    private final NarudzbaProducer producer;

    public NarudzbaConsumer(ProdavnicaRepository prodavnicaRepository,
                            AnalizaService analizaService,
                            NarudzbaProducer producer) {
        this.prodavnicaRepository = prodavnicaRepository;
        this.analizaService = analizaService;
        this.producer = producer;
    }

    @KafkaListener(
            topics = "narudzbe-topic",
            groupId = "narudzbe-grupa",
            containerFactory = "narudzbeKafkaListenerContainerFactory"
    )
    public void primiPoruku(NarudzbaPorukaDTO poruka) {

        Prodavnica prodavnica = prodavnicaRepository.findById(poruka.getProdavnicaId())
                        .orElseThrow(() -> new RuntimeException("Prodavnica nije pronađena."));

        Narudzba narudzba = new Narudzba(
                poruka.getNarudzbaId(),
                poruka.getKupacId(),
                poruka.getCijena(),
                poruka.getNacinPlacanja(),
                prodavnica,
                poruka.getPonasanjeKupca()
        );

        RezultatAnalize rezultat = analizaService.analizirajNarudzbu(narudzba);

        RezultatAnalizeDTO rezultatDto = new RezultatAnalizeDTO(
                narudzba.getNarudzbaId(),
                rezultat.isSumnjiva(),
                rezultat.getNivoRizika(),
                rezultat.getRazlog(),
                poruka.getCorrelationId()
        );

        producer.posaljiRezultat(rezultatDto);
    }
}