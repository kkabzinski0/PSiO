import java.io.Serializable;

public class WynagrodzenieZPremia implements ObliczanieWynagrodzenia, Serializable {
    private final int premia;

    public WynagrodzenieZPremia(int premia) {
        this.premia = premia;
    }

    @Override
    public int obliczWynagrodzenie(Osoba osoba) {
        if (osoba instanceof Administrator a) {
            return a.getPensjaMiesieczna() + premia;
        }
        if (osoba instanceof Wykladowca w) {
            return w.getLiczbaGodzinTygodniowo() * w.getStawkaGodzinowa() * 4 + premia;
        }
        return 0;
    }

}
