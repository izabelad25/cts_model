package cts.compositeSTB.implementare;

public interface INod {
    void adaugaNod(INod nod);
    void stergeNod(int i);
    INod getNod(int i);

    String getInfo();
}
