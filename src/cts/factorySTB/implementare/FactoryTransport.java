package cts.factorySTB.implementare;

import java.util.HashMap;
import java.util.Map;

public class FactoryTransport {
    private static Map<TipMT, AMijlocTransport> colectie = new HashMap<>();
    static {
        colectie.put(TipMT.STB, new STB(TipMT.STB, 50));
        colectie.put(TipMT.METROU, new Metrou(TipMT.METROU, 200));
        colectie.put(TipMT.TRAMVAI, new Tramvai(TipMT.TRAMVAI, 150));
    }

    public static AMijlocTransport getMijlocDeTransport(TipMT tip){
        return colectie.get(tip);
    }
}
