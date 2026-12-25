package org.example.sumnjivenarudzbe.service;

import org.example.sumnjivenarudzbe.model.Narudzba;
import org.example.sumnjivenarudzbe.model.RezultatAnalize;
import org.example.sumnjivenarudzbe.repository.NarudzbaRepository;
import org.example.sumnjivenarudzbe.repository.RezultatAnalizeRepository;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.stereotype.Service;

@Service
public class AnalizaService {

    private final NarudzbaRepository narudzbaRepo;
    private final RezultatAnalizeRepository rezultatRepo;
    private final KieContainer kieContainer;

    public AnalizaService(NarudzbaRepository narudzbaRepo,
                          RezultatAnalizeRepository rezultatRepo,
                          KieContainer kieContainer) {
        this.narudzbaRepo = narudzbaRepo;
        this.rezultatRepo = rezultatRepo;
        this.kieContainer = kieContainer;
    }

    private void provjeriNarudzbu(Narudzba narudzba) {
        if (narudzba == null)
            throw new IllegalArgumentException("Narudžba nije proslijeđena.");
        if (narudzba.getNarudzbaId() == null || narudzba.getNarudzbaId().isBlank())
            throw new IllegalArgumentException("ID narudžbe nije naveden.");
        if (narudzba.getKupacId() == null || narudzba.getKupacId().isBlank())
            throw new IllegalArgumentException("ID kupca nije naveden.");
        if (narudzba.getCijena() <= 0)
            throw new IllegalArgumentException("Cijena mora biti veća od nule.");
        if (narudzba.getNacinPlacanja() == null || narudzba.getNacinPlacanja().isBlank())
            throw new IllegalArgumentException("Način plaćanja nije naveden.");
        if (narudzba.getPonasanjeKupca() == null)
            throw new IllegalArgumentException("Podaci o ponašanju kupca nisu navedeni.");
    }

    public RezultatAnalize analizirajNarudzbu(Narudzba narudzba) {

        provjeriNarudzbu(narudzba);

        narudzbaRepo.save(narudzba);

        RezultatAnalize rezultat = new RezultatAnalize(narudzba, false, "NIZAK", "");

        KieSession kieSession = kieContainer.newKieSession("narudzbeKSession");

        kieSession.insert(narudzba);
        kieSession.insert(narudzba.getPonasanjeKupca());
        kieSession.insert(rezultat);

        try {
            kieSession.fireAllRules();

            if (rezultat.getRazlog().isEmpty()) {
                rezultat.setRazlog("Narudžba nije označena kao sumnjiva.");
            }
        } finally {
            kieSession.dispose();
        }

        return rezultatRepo.save(rezultat);
    }
}