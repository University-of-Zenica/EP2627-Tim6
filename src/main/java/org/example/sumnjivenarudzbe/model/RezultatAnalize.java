package org.example.sumnjivenarudzbe.model;

public class RezultatAnalize {
    private String narudzbaId;
    private boolean sumnjiva;
    private String nivoRizika;
    private String razlog;

    public RezultatAnalize(){}

    public RezultatAnalize(String narudzbaId, boolean sumnjiva, String nivoRizika, String razlog) {
        this.narudzbaId = narudzbaId;
        this.sumnjiva = sumnjiva;
        this.nivoRizika = nivoRizika;
        this.razlog = razlog;
    }

    public String getNarudzbaId() {
        return narudzbaId;
    }

    public void setNarudzbaId(String narudzbaId) {
        this.narudzbaId = narudzbaId;
    }

    public boolean isSumnjiva() {
        return sumnjiva;
    }

    public void setSumnjiva(boolean sumnjiva) {
        this.sumnjiva = sumnjiva;
    }

    public String getNivoRizika() {
        return nivoRizika;
    }

    public void setNivoRizika(String nivoRizika) {
        this.nivoRizika = nivoRizika;
    }

    public String getRazlog() {
        return razlog;
    }

    public void setRazlog(String razlog) {
        this.razlog = razlog;
    }
}
