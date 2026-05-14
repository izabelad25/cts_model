package cts.commandUsiBus.implementare;

import java.util.List;

public class DeschideFortat implements IComanda{
    //comanda concreta
    private List<UsaSTB> executantColectie;

    public DeschideFortat(List<UsaSTB> executantColectie) {
        this.executantColectie = executantColectie;
    }

    @Override
    public void executa() {
        for(UsaSTB usa: executantColectie){
            usa.deschideUsa();
        }
    }
}
