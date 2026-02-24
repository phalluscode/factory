public class RollerCoaster extends Atrakcja {

    public RollerCoaster(String nazwa, int minimalny_wiek) {
        super(nazwa, minimalny_wiek);
    }

    @Override
    void uruchom() {
        System.out.println("Uruchomiono Roller Coaster");
    }

    @Override
    void zatrzymaj() {
        System.out.println("Zatrzymano Roller Coaster.");
    }
}
