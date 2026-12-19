package org.example.sumnjivenarudzbe.model;

import jakarta.persistence.*;

@Entity
public class Narudzba {

    @Id
    private String narudzbaId;

    private String kupacId;
    private double cijena;
    private String nacinPlacanja;

    @ManyToOne
    @JoinColumn(name = "prodavnicaId")
    private Prodavnica prodavnica;

    @Embedded
    private PonasanjeKupca ponasanjeKupca;

    public Narudzba() {}

    public Narudzba(String narudzbaId, String kupacId, double cijena, String nacinPlacanja, Prodavnica prodavnica, PonasanjeKupca ponasanjeKupca) {
        this.narudzbaId = narudzbaId;
        this.kupacId = kupacId;
        this.cijena = cijena;
        this.nacinPlacanja = nacinPlacanja;
        this.prodavnica = prodavnica;
        this.ponasanjeKupca = ponasanjeKupca;
    }

    public String getNarudzbaId() {
        return narudzbaId;
    }

    public void setNarudzbaId(String narudzbaId) {
        this.narudzbaId = narudzbaId;
    }

    public String getKupacId() {
        return kupacId;
    }

    public void setKupacId(String kupacId) {
        this.kupacId = kupacId;
    }

    public double getCijena() {
        return cijena;
    }

    public void setCijena(double cijena) {
        this.cijena = cijena;
    }

    public String getNacinPlacanja() {
        return nacinPlacanja;
    }

    public void setNacinPlacanja(String nacinPlacanja) {
        this.nacinPlacanja = nacinPlacanja;
    }

    public Prodavnica getProdavnica() {return prodavnica; }

    public void setProdavnica(Prodavnica prodavnica) {this.prodavnica = prodavnica; }

    public PonasanjeKupca getPonasanjeKupca() {
        return ponasanjeKupca;
    }

    public void setPonasanjeKupca(PonasanjeKupca ponasanjeKupca) {
        this.ponasanjeKupca = ponasanjeKupca;
    }
}
