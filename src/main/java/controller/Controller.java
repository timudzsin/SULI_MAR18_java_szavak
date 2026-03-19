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

        view.kiir("0. A szavak:   " + model.getSzavak());
        view.kiir("1. A fájlban lévő szavak száma:   " + model.szavakSzama());
        view.kiir("2. A leghosszabb szó:   " + model.leghosszabbSzo());
        view.kiir("3. Hány szóban van 'e' betű?   " + model.hanySzobanVanEgyKarakter('e'));
        view.kiir("4. Cseréld fel a 2. szó első és utolsó betűit:   " + model.csereSzoElsoEsUtolsoBetuit(1));
        view.kiir("5. Szerepel-e benne egy szó kétszer?   " + model.vanEEgyformaSzo());
    }
}