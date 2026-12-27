package org.example.sumnjivenarudzbe.dto;

public class NarudzbaDetaljiDTO {

    private String narudzbaId;
    private String kupacId;
    private double cijena;
    private String nacinPlacanja;
    private String nazivProdavnice;
    private boolean sumnjiva;
    private String nivoRizika;
    private String razlog;

    public NarudzbaDetaljiDTO(String narudzbaId, String kupacId,
                              double cijena, String nacinPlacanja,
                              String nazivProdavnice, boolean sumnjiva,
                              String nivoRizika, String razlog) {
        this.narudzbaId = narudzbaId;
        this.kupacId = kupacId;
        this.cijena = cijena;
        this.nacinPlacanja = nacinPlacanja;
        this.nazivProdavnice = nazivProdavnice;
        this.sumnjiva = sumnjiva;
        this.nivoRizika = nivoRizika;
        this.razlog = razlog;
    }

    public String getNarudzbaId() {
        return narudzbaId;
    }

    public String getKupacId() {
        return kupacId;
    }

    public double getCijena() {
        return cijena;
    }

    public String getNacinPlacanja() {
        return nacinPlacanja;
    }

    public String getNazivProdavnice() {
        return nazivProdavnice;
    }

    public boolean isSumnjiva() {
        return sumnjiva;
    }

    public String getNivoRizika() {
        return nivoRizika;
    }

    public String getRazlog() {
        return razlog;
    }
}
