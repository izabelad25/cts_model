package cts.commandUsiBus.implementare;

import java.util.List;

public class PanouControl {
    //invoker
    private IComanda buton1;
    private IComanda buton2;


    public void setButon1(IComanda buton1) {
        this.buton1 = buton1;
    }

    public void setButon2(IComanda buton2) {
        this.buton2 = buton2;
    }

    public void apasaButon1(){
        System.out.println("A fost apasat butonul 1 == DESCHIDE FORTAT TOATE USILE");
        this.buton1.executa();
    }

    public void apasaButon2(){
        System.out.println("A fost apasat butonul 2 == SETEAZA TOATE USILE PE MOD LIBER");
        this.buton2.executa();
    }
}
