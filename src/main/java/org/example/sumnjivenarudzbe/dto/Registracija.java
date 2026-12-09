package org.example.sumnjivenarudzbe.dto;

public class Registracija {
    private String naziv;
    private String email;
    private String lozinka;

    public Registracija() {}

    public Registracija(String naziv, String email, String lozinka) {
        this.naziv = naziv;
        this.email = email;
        this.lozinka = lozinka;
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
}

