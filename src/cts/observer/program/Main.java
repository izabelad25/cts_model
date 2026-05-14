package cts.observer.program;

import cts.observer.implementare.Autobuz;
import cts.observer.implementare.Calator;

public class Main {
    public static void main(String[] args) {
        Calator o1 = new Calator("andrei popa");
        Calator o2 = new Calator("alina");
        Calator o3 = new Calator("delia");
        Calator o4 = new Calator("sonia");

        Autobuz stb1 = new Autobuz(104);
        Autobuz stb2 = new Autobuz(405);
        Autobuz stb3 = new Autobuz(100);


        stb1.abonareObservator(o1);
        stb1.abonareObservator(o2);
        stb1.abonareObservator(o3);

        stb2.abonareObservator(o1);
        stb2.abonareObservator(o4);

        stb3.abonareObservator(o3);
        stb3.abonareObservator(o4);

        stb1.pornesteInCursa();
        stb2.pornesteInCursa();
        stb3.pornesteInCursa();

        stb3.dezabonareObservator(o4);
        stb1.dezabonareObservator(o1);

        stb1.pornesteInCursa();
        stb2.pornesteInCursa();
        stb3.pornesteInCursa();
    }
}
