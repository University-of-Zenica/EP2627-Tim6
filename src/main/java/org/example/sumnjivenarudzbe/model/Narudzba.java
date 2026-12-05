package org.example.sumnjivenarudzbe.model;

public class Narudzba {
    private String narudzbaId;
    private String kupacId;
    private double cijena;
    private String nacinPlacanja;
    private PonasanjeKupca ponasanjeKupca;

    public Narudzba() {
    }

    public Narudzba(String narudzbaId, String kupacId, double cijena, String nacinPlacanja, PonasanjeKupca ponasanjeKupca) {
        this.narudzbaId = narudzbaId;
        this.kupacId = kupacId;
        this.cijena = cijena;
        this.nacinPlacanja = nacinPlacanja;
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

    public PonasanjeKupca getPonasanjeKupca() {
        return ponasanjeKupca;
    }

    public void setPonasanjeKupca(PonasanjeKupca ponasanjeKupca) {
        this.ponasanjeKupca = ponasanjeKupca;
    }
}
