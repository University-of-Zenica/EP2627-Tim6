package org.example.sumnjivenarudzbe.kafka;

import org.example.sumnjivenarudzbe.dto.RezultatAnalizeDTO;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class RezultatConsumer {

    private final NarudzbaProducer producer;

    public RezultatConsumer(NarudzbaProducer producer) {
        this.producer = producer;
    }

    @KafkaListener(
            topics = "rezultati-topic",
            groupId = "rezultati-grupa",
            containerFactory = "rezultatKafkaListenerContainerFactory"
    )
    public void primiRezultat(RezultatAnalizeDTO rezultat) {
        producer.primiRezultat(rezultat);
    }
}