package cts.observer.implementare;

public interface IObservabil {
    //autobuz
    void abonareObservator(IObserver calator);
    void dezabonareObservator(IObserver calator);
    void notificaObservatori(String mesaj);
}
