package cts.commandUsiBus.program;

import cts.commandUsiBus.implementare.DeschideFortat;
import cts.commandUsiBus.implementare.PanouControl;
import cts.commandUsiBus.implementare.UsaModLiber;
import cts.commandUsiBus.implementare.UsaSTB;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //3 usi/stb
        //soferul are cate 1 btn pt punere usi in mod liber
        //cate 1 btn pt deschidere fortata
        //total 6 butoane

        //modul simplificare
        // 1 btn == pune toate usile in mod liber
        // 1 btn == deschide toate usile fortat

        //construim un bus
        List<UsaSTB> usiSTB = new ArrayList<>();
        usiSTB.add(new UsaSTB(1));
        usiSTB.add(new UsaSTB(2));
        usiSTB.add(new UsaSTB(3));

        PanouControl panouControl = new PanouControl();
        panouControl.setButon1(new DeschideFortat(usiSTB));
        panouControl.setButon2(new UsaModLiber(usiSTB));

        panouControl.apasaButon1();
        panouControl.apasaButon2();
    }
}
