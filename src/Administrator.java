import java.io.Serializable;

public class Administrator extends PracownikUczelni implements Serializable {
    private String stanowisko;
    private int pensjaMiesieczna;
    private String dzial;

    public Administrator() {
        super();
        stanowisko = "brak";
        pensjaMiesieczna = 4666;
        dzial = "brak";
        strategiaWynagrodzenia = new WynagrodzeniePracownikaAdministracyjnego();
    }

    public Administrator(String imie, String nazwisko, String PESEL, String numerKarty, String dataWaznosciKarty, String wydzial, Sala przypisanaSala, String stanowisko, int pensjaMiesieczna, String dzial) {
        super(imie, nazwisko, PESEL, numerKarty, dataWaznosciKarty, wydzial, przypisanaSala);
        this.stanowisko = stanowisko;
        this.pensjaMiesieczna = pensjaMiesieczna;
        this.dzial = dzial;
        this.strategiaWynagrodzenia = new WynagrodzeniePracownikaAdministracyjnego();
    }

    public String getStanowisko() {
        return stanowisko;
    }

    public int getPensjaMiesieczna() {
        return pensjaMiesieczna;
    }

    public String getDzial() {
        return dzial;
    }

    @Override
    public void getStan() {
        super.getStan();
        System.out.println("Stanowisko: " + getStanowisko());
        System.out.println("Pensja miesięczna: " + getPensjaMiesieczna());
        System.out.println("Dział: " + getDzial());
    }

    public void setStanowisko(String stanowisko) {
        this.stanowisko = stanowisko;
    }

    public void setPensjaMiesieczna(int pensjaMiesieczna) {
        this.pensjaMiesieczna = pensjaMiesieczna;
    }

    public void setDzial(String dzial) {
        this.dzial = dzial;
    }

    @Override
    public String pobierzRole() {
        return "Administrator";
    }

}
