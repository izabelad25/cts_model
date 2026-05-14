package cts.observer.implementare;

public class Calator implements IObserver{
    private String nume;

    public Calator(String nume) {
        this.nume = nume;
    }

    @Override
    public void getMesaj(String mesaj) {
        System.out.println(this.nume + " a primit -> NOTIFICARE--> "+mesaj);
    }

    @Override
    public String toString() {
        return "Calator{" +
                "nume='" + nume + '\'' +
                '}';
    }
}
