package hu.szamalk.models;

import java.time.LocalDate;

public class BirHatarozatModel extends DokuModel {

    private String ugySzam;

    public BirHatarozatModel(String azon, String cim, LocalDate letrehozasDatuma, String ugySzam) {
        super(azon, cim, letrehozasDatuma);
        this.ugySzam = ugySzam;
    }

    public String getUgySzam() { return ugySzam; }

    @Override
    public String toString() {
        return "Bírósági határozat | " + super.toString() + ", Ügyszám: " + ugySzam;
    }
}
