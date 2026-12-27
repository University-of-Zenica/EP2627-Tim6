package org.example.sumnjivenarudzbe.dto;

public class ProdavnicaPregledDTO {

    private Long id;
    private String naziv;
    private String email;

    public ProdavnicaPregledDTO(Long id, String naziv, String email) {
        this.id = id;
        this.naziv = naziv;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getNaziv() {
        return naziv;
    }

    public String getEmail() {
        return email;
    }
}
