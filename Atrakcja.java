public abstract class Atrakcja {

    String nazwa;
    int minimalny_wiek;
    boolean uruchomiona;

    public Atrakcja(String nazwa, int minimalny_wiek) {
        this.nazwa = nazwa;
        this.minimalny_wiek = minimalny_wiek;
    }

    abstract void uruchom();

    abstract void zatrzymaj();

    boolean czyMoznaWejsc(int wiekKlienta) {
        return (wiekKlienta > minimalny_wiek) ? true : false;
    }

    class Operator {

        String imie;

        Operator(String imie) {
            this.imie = imie;
        }

        public void rozpocznijAtrakcje() {}

        void rozpocznijZmiane(boolean state) {
            if (!state) if (Atrakcja.this.uruchomiona) {
                Atrakcja.this.uruchomiona = false;
                System.out.println(
                    "Zakonczono atrakcje " + Atrakcja.this.nazwa
                );
            } else {
                if (!Atrakcja.this.uruchomiona) {
                    Atrakcja.this.uruchomiona = true;
                    System.out.println(
                        "Rozpoczeto atrakcje " + Atrakcja.this.nazwa
                    );
                }
            }
        }
    }
}
