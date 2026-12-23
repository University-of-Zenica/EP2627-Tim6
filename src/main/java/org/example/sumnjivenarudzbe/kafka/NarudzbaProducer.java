package org.example.sumnjivenarudzbe.kafka;

import org.example.sumnjivenarudzbe.dto.NarudzbaPorukaDTO;
import org.example.sumnjivenarudzbe.dto.RezultatAnalizeDTO;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class NarudzbaProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final Map<String, CompletableFuture<RezultatAnalizeDTO>> odgovori =
            new ConcurrentHashMap<>();

    public NarudzbaProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void posaljiNarudzbu(NarudzbaPorukaDTO narudzba) {
        kafkaTemplate.send("narudzbe-topic", narudzba);
    }

    public void posaljiRezultat(RezultatAnalizeDTO rezultat) {
        kafkaTemplate.send("rezultati-topic", rezultat);
    }

    public CompletableFuture<RezultatAnalizeDTO> registrujZahtjev(String correlationId) {
        CompletableFuture<RezultatAnalizeDTO> odgovor = new CompletableFuture<>();
        odgovori.put(correlationId, odgovor);
        return odgovor;
    }

    public void primiRezultat(RezultatAnalizeDTO rezultat) {
        CompletableFuture<RezultatAnalizeDTO> odgovor =
                odgovori.remove(rezultat.getCorrelationId());

        if (odgovor != null) {
            odgovor.complete(rezultat);
        }
    }

    public void otkaziZahtjev(String correlationId) {
        CompletableFuture<RezultatAnalizeDTO> odgovor =
                odgovori.remove(correlationId);

        if (odgovor != null) {
            odgovor.cancel(true);
        }
    }
}