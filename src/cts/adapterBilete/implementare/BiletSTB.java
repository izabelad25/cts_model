package cts.adapterBilete.implementare;

public class BiletSTB implements IBiletSTB{
    private int calatoriiDisponibile;

    public BiletSTB(int calatoriiDisponibile) {
        this.calatoriiDisponibile = calatoriiDisponibile;
    }

    public int getCalatoriiDisponibile() {
        return calatoriiDisponibile;
    }

    public void setCalatoriiDisponibile(int calatoriiDisponibile) {
        this.calatoriiDisponibile = calatoriiDisponibile;

    }

    @Override
    public boolean valideazaBiletSTB(int calatoriiDisponibile) {
        if(calatoriiDisponibile>0){
            System.out.println("S-a validat bilet cu software STB");
            return true;
        }
        else{
            System.out.println("Bilet invalid cu software STB");
            return false;
        }

    }
}
