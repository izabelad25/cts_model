package cts.adapterBilete.implementare;

public class Adapter implements IBiletMetrou{
    private IBiletSTB referinta;

    public Adapter(IBiletSTB referinta) {
        this.referinta = referinta;
    }


    private int transformareInput(int zilePanaLaExpirare){
        if(zilePanaLaExpirare>0){
            return 1;
        }
        else{
            return 0;
        }
    }

    @Override
    public boolean valideazaBiletMetrou(int zilePanaLaExpirare) {
        return referinta.valideazaBiletSTB(transformareInput(zilePanaLaExpirare));
    }
}
