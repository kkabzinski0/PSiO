public class WynagrodzeniePracownikaAdministracyjnego implements ObliczanieWynagrodzenia {
    @Override
    public int obliczWynagrodzenie(Osoba osoba) {
        if (osoba instanceof Administrator a) {
            return a.getPensjaMiesieczna();
        }
        return 0;
    }
}
