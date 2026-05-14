package cts.commandUsiBus.implementare;

public class UsaSTB {
    //executant
    private int nrUsa;
    private boolean esteModLiber;
    private boolean esteDeschisa;

    public UsaSTB(int nrUsa) {
        this.nrUsa=nrUsa;
        this.esteModLiber = false;
        this.esteDeschisa = false;
    }

    public int getNrUsa() {
        return nrUsa;
    }

    public boolean isEsteModLiber() {
        return esteModLiber;
    }

    public UsaSTB setEsteModLiber(boolean esteModLiber) {
        this.esteModLiber = esteModLiber;
        return this;
    }

    public boolean isEsteDeschisa() {
        return esteDeschisa;
    }

    public UsaSTB setEsteDeschisa(boolean esteDeschisa) {
        this.esteDeschisa = esteDeschisa;
        return this;
    }

    public void deschideUsa(){
        System.out.println("Usa "+ this.nrUsa + " a fost deschisa fortat");
        this.esteDeschisa = true;
    }

    public void seteazaUsaModLiber(){
        System.out.println("Usa "+ this.nrUsa + " setata pe mod liber");
        this.esteModLiber = true;
    }
}
