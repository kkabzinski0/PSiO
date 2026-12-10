import java.io.Serializable;

public class WynagrodzeniePracownikaAdministracyjnego implements ObliczanieWynagrodzenia, Serializable {
    @Override
    public int obliczWynagrodzenie(Osoba osoba) {
        if (osoba instanceof Administrator a) {
            return a.getPensjaMiesieczna();
        }
        return 0;
    }
}
