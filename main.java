public class main {

    public static void main(String[] args) {
        Dyspozytornia d = new Dyspozytornia();
        AtrakcjaFactory factory = new AtrakcjaFactory();

        Atrakcja rc = factory.stworzAtrakcje("roller");
        Atrakcja mlyn = factory.stworzAtrakcje("mlyn");
        Atrakcja dom = factory.stworzAtrakcje("dom");

        d.dodaj(rc);
        d.dodaj(mlyn);
        d.dodaj(dom);

        Atrakcja.Operator opRc = rc.new Operator("A");
        Atrakcja.Operator opMlyn = mlyn.new Operator("B");
        Atrakcja.Operator opDom = dom.new Operator("C");

        opRc.rozpocznijZmiane(true);
        opMlyn.rozpocznijZmiane(true);
        opDom.rozpocznijZmiane(true);

        opMlyn.rozpocznijZmiane(false);

        d.uruchomWszystko();

        d.zatrzymajWszystko();
        d.wyswietlAtrakcje();
    }
}
