import java.util.ArrayList;
import java.util.List;

class Dyspozytornia {

    List<Atrakcja> atrakcje = new ArrayList<>();

    boolean istnieje = false;

    Dyspozytornia stworz() {
        if (!istnieje) {
            istnieje = true;
            return new Dyspozytornia();
        } else System.err.println("Dyspozytornia juz istnieje.");
        return null;
    }

    void dodaj(Atrakcja a) {
        atrakcje.add(a);
    }

    void wyswietlAtrakcje() {
        for (Atrakcja a : atrakcje) System.out.println(a);
    }

    void uruchomWszystko() {
        for (Atrakcja a : atrakcje) {
            if (!a.uruchomiona) a.uruchom();
        }
    }

    void zatrzymajWszystko() {
        for (Atrakcja a : atrakcje) {
            if (a.uruchomiona) a.zatrzymaj();
        }
    }
}
