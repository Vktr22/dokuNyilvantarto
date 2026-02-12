package hu.szamalk.models;

import java.time.LocalDate;

public class SzerzodesModel extends DokuModel {

    private int szerzodoFelekSzama;

    public SzerzodesModel(String azon, String cim, LocalDate letrehozasDatuma, int szerzodoFelekSzama) {
        super(azon, cim, letrehozasDatuma);
        this.szerzodoFelekSzama = szerzodoFelekSzama;
    }

    public int getSzerzodoFelekSzama() { return szerzodoFelekSzama; }

    @Override
    public String toString() {
        return "Szerződés | " + super.toString() + ", Felek száma: " + szerzodoFelekSzama;
    }
}