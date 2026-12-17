import java.io.Serializable;
import java.util.Objects;

public class Student extends Osoba implements Serializable {
    private String nrIndeksu;
    private String kierunekStudiow;
    private String wydzial;
    private int liczbaZajecTygodniowo;
    private boolean czyWyspany;
    private int maxPrzedmiotow;
    private int aktualnaLiczbaPrzedmiotow;
    private Przedmiot[] przedmioty;
    private ObliczanieStypendium strategiaStypendium;

    public Student() {
        super();
        nrIndeksu = "000000";
        kierunekStudiow = "brak";
        wydzial = "brak";
        liczbaZajecTygodniowo = 0;
        czyWyspany = false;
        maxPrzedmiotow = 10;
        aktualnaLiczbaPrzedmiotow = 0;
        przedmioty = new Przedmiot[maxPrzedmiotow];
        strategiaStypendium = new ZwykleStypendium();
    }

    public Student(String nrIndeksu, String imie, String nazwisko, String PESEL, String kierunekStudiow, String wydzial, int liczbaZajecTygodniowo, boolean czyWyspany, int maxPrzedmiotow) {
        super(imie, nazwisko, PESEL);
        this.nrIndeksu = nrIndeksu;
        this.kierunekStudiow = kierunekStudiow;
        this.wydzial = wydzial;
        this.liczbaZajecTygodniowo = liczbaZajecTygodniowo;
        this.czyWyspany = czyWyspany;
        if (maxPrzedmiotow >= 0) this.maxPrzedmiotow = maxPrzedmiotow;
        else {
            System.out.println("Maksymalna liczba przedmiotów nie może być ujemna. Ustawiam na zero");
            this.maxPrzedmiotow = 0;
        }
        this.aktualnaLiczbaPrzedmiotow = 0;
        this.przedmioty = new Przedmiot[this.maxPrzedmiotow];
        this.strategiaStypendium=new ZwykleStypendium();
    }

    public String getNrIndeksu() {
        return nrIndeksu;
    }

    public String getKierunekStudiow() {
        return kierunekStudiow;
    }

    public String getWydzial() {
        return wydzial;
    }

    public int getLiczbaZajecTygodniowo() {
        return liczbaZajecTygodniowo;
    }

    public boolean getCzyWyspany() {
        return czyWyspany;
    }

    public int getMaxPrzedmiotow() {
        return maxPrzedmiotow;
    }

    public Przedmiot[] getPrzedmioty() { // zwracamy kopie tablicy zeby nie bylo problemu z kontrolowaniem stanu
        Przedmiot[] kopia = new Przedmiot[aktualnaLiczbaPrzedmiotow];
        System.arraycopy(przedmioty, 0, kopia, 0, aktualnaLiczbaPrzedmiotow);
        return kopia;
    }

    @Override
    public void getStan() {
        super.getStan();
        System.out.println("Numer indeksu: " + getNrIndeksu());
        System.out.println("Kierunek studiów: " + getKierunekStudiow());
        System.out.println("Wydział: " + getWydzial());
        System.out.println("Liczba zajęć tygodniowo: " + getLiczbaZajecTygodniowo());
        System.out.println("Czy wyspany: " + getCzyWyspany());
        System.out.println("Przedmioty: ");
        for (int i = 0; i < aktualnaLiczbaPrzedmiotow; i++) {
            przedmioty[i].getStan();
        }
        System.out.println("Kwota stypendium: " + obliczStypendium());
        System.out.println("Średnia: " + getSrednia());
    }

    public void setNrIndeksu(String nrIndeksu) {
        this.nrIndeksu = nrIndeksu;
    }

    public void setKierunekStudiow(String kierunekStudiow) {
        this.kierunekStudiow = kierunekStudiow;
    }

    public void setWydzial(String wydzial) {
        this.wydzial = wydzial;
    }

    public void setLiczbaZajecTygodniowo(int liczbaZajecTygodniowo) {
        this.liczbaZajecTygodniowo = liczbaZajecTygodniowo;
    }

    public void setCzyWyspany(boolean czyWyspany) {
        this.czyWyspany = czyWyspany;
    }

    public void setMaxPrzedmiotow(int nowaPojemnosc) {
        if (nowaPojemnosc < 0) {
            System.out.println("Nowa pojemność nie może być ujemna");
            return;
        }
        if (aktualnaLiczbaPrzedmiotow > nowaPojemnosc) {
            System.out.println("Nie możesz ustawić liczby przedmiotów na niższą niż jest aktualnie.");
            return;
        }

        Przedmiot[] nowa = new Przedmiot[nowaPojemnosc];
        if (aktualnaLiczbaPrzedmiotow >= 0) System.arraycopy(przedmioty, 0, nowa, 0, aktualnaLiczbaPrzedmiotow);
        przedmioty = nowa;
        maxPrzedmiotow = nowaPojemnosc;
    }

    // metody
    @Override
    public String pobierzRole() {
        return "Student";
    }

    public void dodajPrzedmiot(String nazwa, String miejsceZajec) {
        if (aktualnaLiczbaPrzedmiotow == maxPrzedmiotow) {
            System.out.println("Nie można dodać więcej przedmiotów. Zwiększ ich ilość");
        } else {
            przedmioty[aktualnaLiczbaPrzedmiotow++] = new Przedmiot(nazwa, miejsceZajec);
        }
    }

    public void dodajPrzedmiot(String nazwa, int ocenaKoncowa, String miejsceZajec) {
        if (aktualnaLiczbaPrzedmiotow == maxPrzedmiotow) {
            System.out.println("Nie można dodać więcej przedmiotów. Zwiększ ich ilość");
        } else {
            przedmioty[aktualnaLiczbaPrzedmiotow++] = new Przedmiot(nazwa, ocenaKoncowa, miejsceZajec);
        }
    }
    public void dodajPrzedmiot(Przedmiot przedmiot) {
        if (aktualnaLiczbaPrzedmiotow == maxPrzedmiotow) {
            System.out.println("Nie można dodać więcej przedmiotów. Zwiększ ich ilość");
        } else {
            przedmioty[aktualnaLiczbaPrzedmiotow++] = przedmiot;
        }
    }

    public void usunPrzedmiot(String nazwa) {
        int indeks_przedmiotu = -1;
        for (int i = 0; i < aktualnaLiczbaPrzedmiotow; i++) {
            if (Objects.equals(przedmioty[i].getNazwa(), nazwa)) {
                indeks_przedmiotu = i;
                break; // zeby usunac ten pierwszy
            }
        }
        if (indeks_przedmiotu == -1) {
            System.out.println("Nie znaleziono przedmiotu.");
            return;
        }
        Przedmiot[] nowa = new Przedmiot[maxPrzedmiotow];
        int licznik = 0;
        for (int i = 0; i < aktualnaLiczbaPrzedmiotow; i++) {
            if (i != indeks_przedmiotu) {
                nowa[licznik] = przedmioty[i];
                licznik++;
            }
        }
        aktualnaLiczbaPrzedmiotow--;
        przedmioty = nowa;
    }

    public void setStrategiaStypendium(ObliczanieStypendium strategia) {
        if (strategia == null) {
            System.out.println("Strategia nie może być null. Nie zmieniam");
            return;
        }
        this.strategiaStypendium= strategia;
    }

    public double obliczStypendium() {
        return strategiaStypendium.obliczStypendium(this);
    }

    public double getSrednia() {
        int suma = 0;
        int lPrzedmiotow=0;
        for(int i=0;i<aktualnaLiczbaPrzedmiotow;i++) {
            Przedmiot przedmiot = przedmioty[i];
            if(przedmiot.getOcenaKoncowa()!=-1) {
                suma+=przedmiot.getOcenaKoncowa();
                lPrzedmiotow++;
            }
        }
        return (double) suma /lPrzedmiotow;
    }
}
