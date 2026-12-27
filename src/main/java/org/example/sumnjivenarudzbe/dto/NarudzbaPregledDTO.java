package org.example.sumnjivenarudzbe.dto;

public class NarudzbaPregledDTO {

    private String narudzbaId;
    private String nazivProdavnice;
    private String nivoRizika;

    public NarudzbaPregledDTO(String narudzbaId, String nazivProdavnice, String nivoRizika) {
        this.narudzbaId = narudzbaId;
        this.nazivProdavnice = nazivProdavnice;
        this.nivoRizika = nivoRizika;
    }

    public String getNarudzbaId() {
        return narudzbaId;
    }

    public String getNazivProdavnice() {
        return nazivProdavnice;
    }

    public String getNivoRizika() {
        return nivoRizika;
    }
}