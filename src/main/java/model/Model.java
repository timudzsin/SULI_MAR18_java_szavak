package model;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Model {
    private List<String> szavak = new ArrayList<>();

    public void beolvasFajl(String fajlNev) {
        try {
            szavak = List.of(Files.readString(Path.of(fajlNev)).split(" "));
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

    public int hanySzobanVanEgyKarakter(char karakter) {
        int db = 0;
        for (int i = 0; i < szavak.size(); i++) {
            if (szavak.get(i).contains(String.valueOf(karakter))) {
                db++;
            }
        }
        return db;
    }

    public String csereSzoElsoEsUtolsoBetuit(int szoIndex) {
        String szo = szavak.get(szoIndex);
        return szo.charAt(szo.length() - 1) + szo.substring(1, szo.length() - 1) + szo.charAt(0);
    }

    public boolean vanEEgyformaSzo() {
        Set<String> ellenorzo = new HashSet<>();
        boolean vanDupla = false;

        for (String szo : szavak) {
            if (!ellenorzo.add(szo)) { // ha már benne van, add() false
                vanDupla = true;
                break;
            }
        }

        return vanDupla;
    }

    public int hanyszorFordulEloEgyBetuEgySzoban(char karakter, int szoIndex) {
        return 404;
    }

    public int hanszorFordulEloEgyBetuASzovegben(char karakter) {
        return 404;
    }
}