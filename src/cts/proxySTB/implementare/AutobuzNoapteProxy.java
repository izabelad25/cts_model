package cts.proxySTB.implementare;

public class AutobuzNoapteProxy implements IAutobuz{
    private IAutobuz autobuz;

    public AutobuzNoapteProxy(IAutobuz autobuz) {
        this.autobuz = autobuz;
    }

    @Override
    public void opresteInStatie() {
        if(autobuz.getNrPersoane()==0){
            System.out.println("Autobuzul nu poate opri daca nu sunt persoane!");
        }else{
            autobuz.opresteInStatie();
        }
    }

    @Override
    public int getNrPersoane() {
        return autobuz.getNrPersoane();
    }
}
