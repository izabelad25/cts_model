package cts.compositeSTB.implementare;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Flota implements INod{
    //nod structura
    private List<INod> listaCopii;

    public Flota() {
        this.listaCopii = new ArrayList<>();
    }

    @Override
    public void adaugaNod(INod nod) {
        if(nod!=null && nod.getClass().equals(Bus.class)){
            listaCopii.add(nod);
        }

    }

    @Override
    public void stergeNod(int i) {
        if(this.listaCopii.get(i)!=null){
            listaCopii.remove(i);
        }
    }

    @Override
    public INod getNod(int i) {
        return listaCopii.get(i);
    }

    @Override
    public String getInfo() {

        String info = "FLOTA \n" + " cu autobuzele: ";
        for(INod bus: listaCopii){
            info+="\n "+ bus.getInfo();
        }
        return info;
    }
}
