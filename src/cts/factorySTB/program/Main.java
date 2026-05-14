package cts.factorySTB.program;

import cts.factorySTB.implementare.AMijlocTransport;
import cts.factorySTB.implementare.FactoryTransport;
import cts.factorySTB.implementare.TipMT;

public class Main {
    public static void main(String[] args) {
       AMijlocTransport stb1 = FactoryTransport.getMijlocDeTransport(TipMT.STB);
       System.out.println(stb1);
    }
}