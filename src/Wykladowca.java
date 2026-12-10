import java.io.Serializable;

public class Wykladowca extends PracownikUczelni implements Serializable {
    private String specjalizacja;
    private int stawkaGodzinowa;
    private int liczbaGodzinTygodniowo;
    private boolean czyMily;
    private int wartoscDorobku;

    public Wykladowca() {
        super();
        specjalizacja = "brak";
        stawkaGodzinowa = 30;
        liczbaGodzinTygodniowo = 0;
        czyMily = true;
        wartoscDorobku = 0;
        strategiaWynagrodzenia = new WynagrodzenieWykladowcy();
    }

    public Wykladowca(String imie, String nazwisko, String PESEL, String numerKarty, String dataWaznosciKarty, String wydzial, Sala przypisanaSala, String specjalizacja, int stawkaGodzinowa, int liczbaGodzinTygodniowo, boolean czyMily, int wartoscDorobku) {
        super(imie, nazwisko, PESEL, numerKarty, dataWaznosciKarty, wydzial, przypisanaSala);
        this.specjalizacja = specjalizacja;
        this.stawkaGodzinowa = stawkaGodzinowa;
        this.liczbaGodzinTygodniowo = liczbaGodzinTygodniowo;
        this.czyMily = czyMily;
        this.wartoscDorobku = wartoscDorobku;
        strategiaWynagrodzenia = new WynagrodzenieWykladowcy();

    }

    public String getSpecjalizacja() {
        return specjalizacja;
    }

    public int getStawkaGodzinowa() {
        return stawkaGodzinowa;
    }

    public int getLiczbaGodzinTygodniowo() {
        return liczbaGodzinTygodniowo;
    }

    public boolean getCzyMily() {
        return czyMily;
    }

    @Override
    public void getStan() {
        super.getStan();
        System.out.println("Specjalizacja: " + getSpecjalizacja());
        System.out.println("Stawka godzinowa: " + getStawkaGodzinowa());
        System.out.println("Liczba godzin w tygodniu: " + getLiczbaGodzinTygodniowo());
        System.out.println("Czy miły: " + getCzyMily());
        System.out.println("Wartość dorobku: " + getWartoscDorobku());
    }

    public void setSpecjalizacja(String specjalizacja) {
        this.specjalizacja = specjalizacja;
    }

    public void setStawkaGodzinowa(int stawkaGodzinowa) {
        this.stawkaGodzinowa = stawkaGodzinowa;
    }

    public void setLiczbaGodzinTygodniowo(int liczbaGodzinTygodniowo) {
        this.liczbaGodzinTygodniowo = liczbaGodzinTygodniowo;
    }

    public void setCzyMily(boolean czyMily) {
        this.czyMily = czyMily;
    }

    // metody
    @Override
    public String pobierzRole() {
        return "Wykładowca";
    }

    public int getWartoscDorobku() {
        return wartoscDorobku;
    }

    public void setWartoscDorobku(int wartoscDorobku) {
        this.wartoscDorobku = wartoscDorobku;
    }
}
