package cts.commandUsiBus.implementare;

import java.util.List;

public class UsaModLiber implements IComanda{
    //comanda concreta
    private List<UsaSTB> executantColectie;

    public UsaModLiber(List<UsaSTB> executantColectie) {
        this.executantColectie = executantColectie;
    }

    @Override
    public void executa() {
        for(UsaSTB usa : executantColectie){
            usa.seteazaUsaModLiber();
        }
    }
}
