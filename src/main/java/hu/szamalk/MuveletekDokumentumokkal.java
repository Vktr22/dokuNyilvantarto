package hu.szamalk;

import hu.szamalk.models.BirHatarozatModel;
import hu.szamalk.models.DokuModel;
import hu.szamalk.models.SzerzodesModel;

import java.io.*;
import java.time.LocalDate;
import java.util.*;


public class MuveletekDokumentumokkal {

    private Set<DokuModel> dokumentumok = new HashSet<>();

    public void loadFromFile(String path) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");

                String tip = parts[0];
                String azon = parts[1];
                String cim = parts[2];
                LocalDate datum = LocalDate.parse(parts[3]);

                switch (tip) {
                    case "SZERZODES" -> dokumentumok.add(
                            new SzerzodesModel(azon, cim, datum, Integer.parseInt(parts[4]))
                    );
                    case "HATAROZAT" -> dokumentumok.add(
                            new BirHatarozatModel(azon, cim, datum, parts[4])
                    );
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<DokuModel> listAll() {
        return new ArrayList<>(dokumentumok);
    }

    public List<DokuModel> searchByCim(String kereses) {
        return dokumentumok.stream()
                .filter(d -> d.getCim().toLowerCase().contains(kereses.toLowerCase()))
                .toList();
    }

}

