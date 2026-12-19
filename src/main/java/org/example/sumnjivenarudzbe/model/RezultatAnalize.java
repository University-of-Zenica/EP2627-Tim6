package org.example.sumnjivenarudzbe.model;

import jakarta.persistence.*;

@Entity
public class RezultatAnalize {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "narudzbaId")
    private Narudzba narudzba;

    private boolean sumnjiva;
    private String nivoRizika;
    private String razlog;

    public RezultatAnalize(){}

    public RezultatAnalize(Narudzba narudzba, boolean sumnjiva, String nivoRizika, String razlog) {
        this.narudzba = narudzba;
        this.sumnjiva = sumnjiva;
        this.nivoRizika = nivoRizika;
        this.razlog = razlog;
    }

    public Narudzba getNarudzba() {
        return narudzba;
    }

    public void setNarudzba(Narudzba narudzba) {
        this.narudzba = narudzba;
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
