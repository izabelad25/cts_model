package cts.observer.implementare;

import java.util.ArrayList;
import java.util.List;

public class Autobuz implements IObservabil{
    private int linie;
    private boolean aPlecat;
    private List<IObserver> abonati;

    public Autobuz(int linie) {
        this.linie = linie;
        this.aPlecat = false;
        this.abonati = new ArrayList<>();
    }


    public void pornesteInCursa(){
        this.aPlecat = true;
        notificaObservatori("Autobuzul de pe linia -> "+this.linie+ " a plecat!");
    }


    @Override
    public void abonareObservator(IObserver calator) {
        if(!abonati.contains(calator)){
            abonati.add(calator);
            System.out.println(calator.toString() + " s-a abonat pe linia -> "+this.linie);
        }
    }

    @Override
    public void dezabonareObservator(IObserver calator) {
        if(abonati.contains(calator)){
            abonati.remove(calator);
            System.out.println(calator.toString() + " s-a dezabonat pe linia -> "+this.linie);
        }
    }

    @Override
    public void notificaObservatori(String mesaj) {
        for(IObserver c : abonati){
            c.getMesaj(mesaj);
        }
    }
}
