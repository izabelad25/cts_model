package cts.adapterBilete.program;

import cts.adapterBilete.implementare.*;

public class Main {
    public static void main(String[] args) {
        BiletMetrou b1Metrou = new BiletMetrou("andrei popa", 5);
        BiletSTB b1Stb = new BiletSTB(10);

        Adapter adaptorBilet = new Adapter(b1Stb);

        b1Metrou.valideazaBiletMetrou(b1Metrou.getZilePanaLaExpirare());
        b1Stb.valideazaBiletSTB(b1Stb.getCalatoriiDisponibile());
        System.out.println("-------------");
        adaptorBilet.valideazaBiletMetrou(b1Metrou.getZilePanaLaExpirare());

    }
}
