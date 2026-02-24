public class DomStrachu extends Atrakcja {

    public DomStrachu(String nazwa, int minimalny_wiek) {
        super(nazwa, minimalny_wiek);
    }

    @Override
    void uruchom() {
        System.out.println("Uruchomiono Dom Strachu");
    }

    @Override
    void zatrzymaj() {
        System.out.println("Zatrzymano Dom Strachu.");
    }
}
