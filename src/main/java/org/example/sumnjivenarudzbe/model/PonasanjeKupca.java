package org.example.sumnjivenarudzbe.model;

import jakarta.persistence.*;

@Embeddable
public class PonasanjeKupca {
    private int brojNarudzbi;
    private int brojNeuspjesnihPlacanja;
    private int brojRazlicitihKartica;
    private int brojNepreuzetihNarudzbi;

    public PonasanjeKupca(){}

    public PonasanjeKupca(int brojNarudzbi, int brojNeuspjesnihPlacanja, int brojRazlicitihKartica, int brojNepreuzetihNarudzbi) {
        this.brojNarudzbi = brojNarudzbi;
        this.brojNeuspjesnihPlacanja = brojNeuspjesnihPlacanja;
        this.brojRazlicitihKartica = brojRazlicitihKartica;
        this.brojNepreuzetihNarudzbi = brojNepreuzetihNarudzbi;
    }

    public int getBrojNarudzbi() {
        return brojNarudzbi;
    }

    public void setBrojNarudzbi(int brojNarudzbi) {
        this.brojNarudzbi = brojNarudzbi;
    }

    public int getBrojNeuspjesnihPlacanja() {
        return brojNeuspjesnihPlacanja;
    }

    public void setBrojNeuspjesnihPlacanja(int brojNeuspjesnihPlacanja) {
        this.brojNeuspjesnihPlacanja = brojNeuspjesnihPlacanja;
    }

    public int getBrojRazlicitihKartica() {
        return brojRazlicitihKartica;
    }

    public void setBrojRazlicitihKartica(int brojRazlicitihKartica) {
        this.brojRazlicitihKartica = brojRazlicitihKartica;
    }

    public int getBrojNepreuzetihNarudzbi() {
        return brojNepreuzetihNarudzbi;
    }

    public void setBrojNepreuzetihNarudzbi(int brojNepreuzetihNarudzbi) {
        this.brojNepreuzetihNarudzbi = brojNepreuzetihNarudzbi;
    }
}
