package cts.proxySTB.program;

import cts.proxySTB.implementare.Autobuz;
import cts.proxySTB.implementare.AutobuzNoapteProxy;
import cts.proxySTB.implementare.IAutobuz;

public class Main {
    public static void main(String[] args) {
        IAutobuz a1 = new Autobuz("model 1", 5);
        IAutobuz a2 = new Autobuz("model 2", 0);
        IAutobuz a3 = new Autobuz("model 1", 15);

        System.out.println("-------");

        a1.opresteInStatie();
        a2.opresteInStatie();
        a3.opresteInStatie();

        System.out.println("---PROXY---");

        IAutobuz proxyBusNoapte1 = new AutobuzNoapteProxy(a1);
        IAutobuz proxyBusNoapte2 = new AutobuzNoapteProxy(a2);
        IAutobuz proxyBusNoapte3 = new AutobuzNoapteProxy(a3);

        proxyBusNoapte1.opresteInStatie();
        proxyBusNoapte2.opresteInStatie();
        proxyBusNoapte3.opresteInStatie();

    }
}
