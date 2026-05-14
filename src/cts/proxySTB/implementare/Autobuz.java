package cts.proxySTB.implementare;

public class Autobuz implements IAutobuz{
    private String model;
    private int nrPersoane;

    public Autobuz(String model, int nrPersoane) {
        this.model = model;
        this.nrPersoane = nrPersoane;
    }

    @Override
    public void opresteInStatie() {
        System.out.println("Autobuzul a oprit in statie!");
    }

    @Override
    public int getNrPersoane() {
        return this.nrPersoane;
    }
}
