package cts.compositeSTB.program;

import cts.compositeSTB.implementare.Bus;
import cts.compositeSTB.implementare.Flota;
import cts.compositeSTB.implementare.INod;

public class Main {
    public static void main(String[] args) {
        //vizualizarea in functie de tip + grup pt care e destinat
        //ierarhie intre tipurile de bus din flota
        // - grup mic = 10 locuri
        // - grup mediu = 30 locuri
        // - grup mare = 50 locuri

        //bus == producator, model, nr locuri

        INod flota1 = new Flota();
        flota1.adaugaNod(new Bus("dacia", "stb", 30));
        flota1.adaugaNod(new Bus("autocar", "bus", 50));
        flota1.adaugaNod(new Bus("nu stiu", "maxi taxi", 10));
        flota1.adaugaNod(new Bus("mercedes", "stb", 50));

        System.out.println(flota1.getInfo());

    }
}
