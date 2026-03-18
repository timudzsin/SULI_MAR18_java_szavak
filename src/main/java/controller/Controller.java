package controller;

import model.Model;
import view.View;

public class Controller {
    private Model model;
    private View view;

    public Controller(Model model, View view) {
        this.model = model;
        this.view = view;
    }

    public void futtat(String fajlNev) {
        model.beolvasFajl(fajlNev);

        view.kiir("1. A fájlban lévő szavak száma: " + model.szavakSzama());
        view.kiir("2. A leghosszabb szó: " + model.leghosszabbSzo());
    }
}