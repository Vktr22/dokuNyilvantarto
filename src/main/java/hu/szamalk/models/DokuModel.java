package hu.szamalk.models;

import java.time.LocalDate;
import java.util.Objects;

public class DokuModel {

    private String azon;
    private String cim;
    private LocalDate letrehozasDatuma;


    public DokuModel(String azon, String cim, LocalDate letrehozasDatuma) {
        this.azon = azon;
        this.cim = cim;
        this.letrehozasDatuma = letrehozasDatuma;
    }

    public String getAzon() {
        return azon;
    }
    public String getCim() {
        return cim;
    }
    public LocalDate getLetrehozasDatuma() {
        return letrehozasDatuma;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DokuModel)) return false;
        DokuModel that = (DokuModel) o;
        return Objects.equals(azon, that.azon);
    }

    @Override
    public int hashCode() {
        return Objects.hash(azon);
    }

    @Override
    public String toString() {
        return "Azon: " + azon + ", Cim: " + cim + ", Letrejott: " + letrehozasDatuma;
    }



}
