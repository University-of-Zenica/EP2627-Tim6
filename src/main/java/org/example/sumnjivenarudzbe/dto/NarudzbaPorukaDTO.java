package org.example.sumnjivenarudzbe.dto;

import org.example.sumnjivenarudzbe.model.PonasanjeKupca;

public class NarudzbaPorukaDTO {

    private String narudzbaId;
    private String kupacId;
    private double cijena;
    private String nacinPlacanja;
    private Long prodavnicaId;
    private String correlationId;
    private PonasanjeKupca ponasanjeKupca;

    public NarudzbaPorukaDTO() {}

    public NarudzbaPorukaDTO(String narudzbaId, String kupacId, double cijena,
                             String nacinPlacanja, Long prodavnicaId, String correlationId,
                             PonasanjeKupca ponasanjeKupca) {
        this.narudzbaId = narudzbaId;
        this.kupacId = kupacId;
        this.cijena = cijena;
        this.nacinPlacanja = nacinPlacanja;
        this.prodavnicaId = prodavnicaId;
        this.correlationId = correlationId;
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

    public Long getProdavnicaId() {
        return prodavnicaId;
    }

    public void setProdavnicaId(Long prodavnicaId) {
        this.prodavnicaId = prodavnicaId;
    }

    public String getCorrelationId() {
        return correlationId;
    }

    public void setCorrelationId(String correlationId) {
        this.correlationId = correlationId;
    }

    public PonasanjeKupca getPonasanjeKupca() {
        return ponasanjeKupca;
    }

    public void setPonasanjeKupca(PonasanjeKupca ponasanjeKupca) {
        this.ponasanjeKupca = ponasanjeKupca;
    }
}