public class AtrakcjaFactory {

    public Atrakcja stworzAtrakcje(String typ) {
        switch (typ) {
            case "mlyn":
                return new DiabelskiMlyn("Mlyn", 10);
            case "dom":
                return new DomStrachu("Dom", 10);
            case "roller":
                return new RollerCoaster("RollerCoaster", 5);
            default:
                return null;
        }
    }
}
