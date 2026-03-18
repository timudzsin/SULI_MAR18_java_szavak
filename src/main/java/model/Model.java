package model;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Model {
    private List<String> szavak = new ArrayList<>();

    public void beolvasFajl(String fajlNev) {
        szavak.clear();
        try {
            String sor = Files.readString(Path.of(fajlNev)); // modern Path.of
            szavak = new ArrayList<>(List.of(sor.split(" ")));
        } catch (IOException e) {
            System.out.println("Hiba a fájl beolvasásakor: " + e.getMessage());
        }
    }

    public List<String> getSzavak() {
        return szavak;
    }

    public int szavakSzama() {
        return szavak.size();
    }

    public String leghosszabbSzo() {
        String leghosszabb = szavak.get(0);
        for (int i = 0; i < szavak.size(); i++) {
            if (szavak.get(i).length() > leghosszabb.length()) {
                leghosszabb = szavak.get(i);
            }
        }
        return leghosszabb;
    }
}