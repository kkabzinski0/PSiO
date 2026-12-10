import java.io.Serializable;

public class WynagrodzenieWykladowcy implements ObliczanieWynagrodzenia, Serializable {
    @Override
    public int obliczWynagrodzenie(Osoba osoba) {
        if (osoba instanceof Wykladowca w) {
            return w.getStawkaGodzinowa() * w.getLiczbaGodzinTygodniowo() * 4;
        }
        return 0;
    }
}
