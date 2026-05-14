package cts.compositeSTB.implementare;

public class Bus implements INod{
    //frunze
    private String producator;
    private String model;
    private int nrLocuri;

    public Bus(String producator, String model, int nrLocuri) {
        this.producator = producator;
        this.model = model;
        this.nrLocuri = nrLocuri;
    }

    public String getProducator() {
        return producator;
    }

    public String getModel() {
        return model;
    }

    public int getNrLocuri() {
        return nrLocuri;
    }

    @Override
    public void adaugaNod(INod nod) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void stergeNod(int i) {
        throw new UnsupportedOperationException();
    }

    @Override
    public INod getNod(int i) {
        throw new UnsupportedOperationException();
    }

    @Override
    public String getInfo() {
        String info="";
        if(this.getNrLocuri()==10){
            info+="        "+ "->"+ this.producator+ " "+ this.model + " "+ this.nrLocuri +" locuri";
        } else if (this.getNrLocuri()==30) {
            info+="    "+ "->"+ this.producator+ " "+ this.model + " "+ this.nrLocuri +" locuri";
        }else {
            info+= "->"+ this.producator+ " "+ this.model + " "+ this.nrLocuri +" locuri";
        }
        return info;
    }
}
