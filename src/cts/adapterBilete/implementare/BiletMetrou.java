package cts.adapterBilete.implementare;

import java.util.Date;

public class BiletMetrou implements IBiletMetrou{
    private String numeClientAbonat;
    private int zilePanaLaExpirare;

    public BiletMetrou(String numeClientAbonat, int zilePanaLaExpirare) {
        this.numeClientAbonat = numeClientAbonat;
        this.zilePanaLaExpirare = zilePanaLaExpirare;
    }

    public String getNumeClientAbonat() {
        return numeClientAbonat;
    }

    public void setNumeClientAbonat(String numeClientAbonat) {
        this.numeClientAbonat = numeClientAbonat;

    }


    public int getZilePanaLaExpirare() {
        return this.zilePanaLaExpirare;
    }

    public void setZilePanaLaExpirare(int zilePanaLaExpirare) {
        this.zilePanaLaExpirare = zilePanaLaExpirare;

    }

    @Override
    public boolean valideazaBiletMetrou(int zilePanaLaExpirare) {
        if(zilePanaLaExpirare>0){
            System.out.println("S-a validat bilet cu software METROU!");
            return true;
        }else{
            System.out.println("Bilet invalid cu software METROU!");
            return false;
        }

    }
}
