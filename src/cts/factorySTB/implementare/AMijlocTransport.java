package cts.factorySTB.implementare;

public abstract class AMijlocTransport {
    private TipMT tip;
    private int nrLocuri;

    public AMijlocTransport(TipMT tip, int nrLocuri) {
        this.tip = tip;
        this.nrLocuri = nrLocuri;
    }

    public TipMT getTip() {
        return tip;
    }

    public int getNrLocuri() {
        return nrLocuri;
    }

    @Override
    public String toString() {
        return "AMijlocTransport{" +
                "tip=" + tip +
                ", nrLocuri=" + nrLocuri +
                '}';
    }
}
