public class DiabelskiMlyn extends Atrakcja {

    public DiabelskiMlyn(String nazwa, int minimalny_wiek) {
        super(nazwa, minimalny_wiek);
    }

    @Override
    void uruchom() {
        System.out.println("Uruchomiono Diabelski Mlyn");
    }

    @Override
    void zatrzymaj() {
        System.out.println("Zatrzymano Diabelski Mlyn.");
    }
}
