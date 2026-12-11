package org.example.sumnjivenarudzbe.model;

import jakarta.persistence.*;

@Entity
public class Prodavnica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String naziv;
    private String email;
    private String lozinka;
    private String apiKljuc;

    public Prodavnica(){}

    public Prodavnica(Long id, String naziv, String email, String lozinka, String apiKljuc) {
        this.id = id;
        this.naziv = naziv;
        this.email = email;
        this.lozinka = lozinka;
        this.apiKljuc = apiKljuc;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLozinka() {
        return lozinka;
    }

    public void setLozinka(String lozinka) {
        this.lozinka = lozinka;
    }

    public String getApiKljuc() {
        return apiKljuc;
    }

    public void setApiKljuc(String apiKljuc) {
        this.apiKljuc = apiKljuc;
    }
}
