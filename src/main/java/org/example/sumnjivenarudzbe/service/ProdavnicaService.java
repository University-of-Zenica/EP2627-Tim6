package org.example.sumnjivenarudzbe.service;

import org.example.sumnjivenarudzbe.dto.Registracija;
import org.example.sumnjivenarudzbe.model.Prodavnica;
import org.example.sumnjivenarudzbe.repository.ProdavnicaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.security.SecureRandom;
import java.util.Base64;

@Service
public class ProdavnicaService {
    private final ProdavnicaRepository repo;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public ProdavnicaService(ProdavnicaRepository repo) {
        this.repo = repo;
    }

    public String registrujProdavnicu(Registracija registracija){
        if(repo.existsByEmail(registracija.getEmail())){
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Ovaj e-mail već postoji! ");
        }

        String hashLozinka = passwordEncoder.encode(registracija.getLozinka());
        String apiKljuc = generisiApiKljuc();
        String hashApiKljuc = passwordEncoder.encode(apiKljuc);

        Prodavnica prodavnica = new Prodavnica(null, registracija.getNaziv(), registracija.getEmail(), hashLozinka, hashApiKljuc);

        repo.save(prodavnica);

        return apiKljuc;
    }

    private String generisiApiKljuc() {
        SecureRandom random = new SecureRandom();

        byte[] bajtovi = new byte[32];
        random.nextBytes(bajtovi);

        return Base64.getUrlEncoder().withoutPadding().encodeToString(bajtovi);
    }

    public Prodavnica pronadjiPoApiKljucu(String apiKljuc) {
        return repo.findAll()
                .stream()
                .filter(prodavnica ->
                        passwordEncoder.matches(apiKljuc, prodavnica.getApiKljuc()))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Neispravan API ključ."
                ));
    }

}
