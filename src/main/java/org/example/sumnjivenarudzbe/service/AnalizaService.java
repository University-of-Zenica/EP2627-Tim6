package org.example.sumnjivenarudzbe.service;

import org.example.sumnjivenarudzbe.model.Narudzba;
import org.example.sumnjivenarudzbe.model.PonasanjeKupca;
import org.example.sumnjivenarudzbe.model.RezultatAnalize;
import org.example.sumnjivenarudzbe.repository.NarudzbaRepository;
import org.example.sumnjivenarudzbe.repository.RezultatAnalizeRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AnalizaService {
    private final NarudzbaRepository narudzbaRepo;
    private final RezultatAnalizeRepository rezultatRepo;

    public AnalizaService(NarudzbaRepository narudzbaRepo, RezultatAnalizeRepository rezultatRepo) {
        this.narudzbaRepo = narudzbaRepo;
        this.rezultatRepo = rezultatRepo;
    }

    private void provjeriNarudzbu(Narudzba narudzba){
        if(narudzba == null) {
            throw new IllegalArgumentException("Narudžba nije proslijeđena.");
        }

        if(narudzba.getNarudzbaId() == null ||
                narudzba.getNarudzbaId().isBlank()){
            throw new IllegalArgumentException("ID narudžbe nije naveden.");
        }

        if (narudzba.getKupacId() == null ||
                narudzba.getKupacId().isBlank()) {
            throw new IllegalArgumentException("ID kupca nije naveden.");
        }

        if (narudzba.getCijena() <= 0) {
            throw new IllegalArgumentException("Cijena mora biti veća od nule.");
        }

        if (narudzba.getNacinPlacanja() == null ||
                narudzba.getNacinPlacanja().isBlank()) {
            throw new IllegalArgumentException("Način plaćanja nije naveden.");
        }

        if (narudzba.getPonasanjeKupca() == null) {
            throw new IllegalArgumentException("Podaci o ponašanju kupca nisu navedeni.");
        }
    }

    public RezultatAnalize analizirajNarudzbu(Narudzba narudzba){
        provjeriNarudzbu(narudzba);

        narudzbaRepo.save(narudzba);

        PonasanjeKupca ponasanje = narudzba.getPonasanjeKupca();

        boolean sumnjiva = false;
        String nivoRizika = "NIZAK";
        List<String> razlozi = new ArrayList<>();

        if(ponasanje.getBrojNeuspjesnihPlacanja() >= 3){
            sumnjiva = true;
            nivoRizika = "VISOK";
            razlozi.add("Kupac ima 3 ili više neuspješnih plaćanja.");
        }

        if(ponasanje.getBrojRazlicitihKartica() >= 3){
            sumnjiva = true;
            nivoRizika = "VISOK";
            razlozi.add("Kupac je koristio 3 ili više različitih kartica.");
        }

        if(ponasanje.getBrojNepreuzetihNarudzbi() >= 2){
            sumnjiva = true;

            if(!nivoRizika.equals("VISOK")){
                nivoRizika = "SREDNJI";
            }

            razlozi.add("Kupac ima 2 ili više nepreuzetih narudžbi.");
        }

        if(narudzba.getCijena() > 1000){
            sumnjiva = true;

            if(!nivoRizika.equals("VISOK")){
                nivoRizika = "SREDNJI";
            }

            razlozi.add("Vrijednost narudžbe prelazi 1000 KM.");
        }

        int pokazatelj = 0;

        if(ponasanje.getBrojNeuspjesnihPlacanja() > 0){
            pokazatelj++;
        }

        if(ponasanje.getBrojRazlicitihKartica() > 1){
            pokazatelj++;
        }

        if(ponasanje.getBrojNepreuzetihNarudzbi() > 0){
            pokazatelj++;
        }

        if(pokazatelj >= 2){
            sumnjiva = true;
            nivoRizika = "VISOK";
            razlozi.add("Kombinacija više sumnjivih pokazatelja.");
        }

        String razlog;

        if(razlozi.isEmpty()){
            razlog = "Nisu pronađeni sumnjivi pokazatelji.";
        }else{
            razlog = String.join("\n", razlozi);
        }

        RezultatAnalize rezultat = new RezultatAnalize(narudzba, sumnjiva, nivoRizika, razlog);

        return rezultatRepo.save(rezultat);
    }
}
