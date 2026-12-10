import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public abstract class Osoba implements Serializable {
    private String imie;
    private String nazwisko;
    private String PESEL;
    protected ObliczanieWynagrodzenia strategiaWynagrodzenia;

    // konstruktor domyslny
    public Osoba() {
        this.imie = "brak";
        this.nazwisko = "brak";
        this.PESEL = "brak";
        this.strategiaWynagrodzenia = new BrakWynagrodzenia();
    }

    // konstruktor przeciążony
    public Osoba(String imie, String nazwisko, String PESEL) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.strategiaWynagrodzenia = new BrakWynagrodzenia();
        //setPESEL(PESEL); dwie opcje
        if (!czyPESELpoprawny(PESEL)) {
            System.out.println("Numer PESEL nieprawidłowy. Ustawiam jako brak nr PESEL");
            this.PESEL = "brak";
        } else this.PESEL = PESEL;
    }

    private boolean maPESEL() {
        return !(Objects.equals(PESEL, "brak"));
    }

    private static boolean czyPESELpoprawny(String PESEL) {
        if (PESEL == null || PESEL.length() != 11) {
            return false;
        }
        for (int i = 0; i < 11; i++) {
            char c = PESEL.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        int[] dataUrodzenia = dataUrodzenia(PESEL);
        int rok = dataUrodzenia[0];
        int miesiac = dataUrodzenia[1];
        int dzien = dataUrodzenia[2];
        if (!Data.czyDataPoprawna(rok, miesiac, dzien)) return false;
        int[] wagi = {1, 3, 7, 9};
        int suma = 0;
        for (int i = 0; i < 10; i++) {
            int curr = PESEL.charAt(i) - '0';
            suma += (curr * wagi[i % 4]);
        }
        if (suma > 10) suma = suma % 10;
        return (10 - suma) % 10 == PESEL.charAt(10) - '0';
    }

    // zwraca date urodzenia w formacie RRMMDD, nie sprawdza czy data jest poprawna, bo sprawdzamy wyzejm
    private static int[] dataUrodzenia(String PESEL) {
        String RR = PESEL.substring(0, 2);
        String MM = PESEL.substring(2, 4);
        String DD = PESEL.substring(4, 6);
        // dzieki petli wczesniej wiemy ze dane sa napewno prawidlowe
        int rok = Integer.parseInt(RR);
        int zakodowany_miesiac = Integer.parseInt(MM);
        int dzien = Integer.parseInt(DD);
//        System.out.println(rok);
//        System.out.println(zakodowany_miesiac);
//        System.out.println(dzien);
        // MM ma też w sobie stulecie, 01-12 - 19xx, 21-32 - 20xx
        // mozna wiec zrobic zakodowany_miesiac % 20 -> dostaniemy liczbe z przedzialu 0-12;
        // a stulecie mozemy wyciagnac /20
        // wartosci stulecia:
        // 01-12 - 1900
        // 21-32 - 2000
        // 41-52 - 2100
        // 61-72 - 2200
        // 81-92 - 1800
        // wiec stworzmy sobie tablice taka odpowiednia
        int[] stulecia = {1900, 2000, 2100, 2200, 1800};
        rok = stulecia[zakodowany_miesiac / 20] + rok;
        int miesiac = zakodowany_miesiac % 20;
        //System.out.println(rok);
        //System.out.println(miesiac);
        //System.out.println(dzien);
        return new int[]{rok, miesiac, dzien};
    }


    public String getImie() {
        return imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public String getPESEL() {
        return PESEL;
    }

    public String getPlec() {
        if (!maPESEL()) return "brak";
        return (PESEL.charAt(9) - '0') % 2 == 0 ? "Kobieta" : "Mężczyzna";
    }

    public int[] getDataUrodzenia() { // zwraca date urodzenia jako tablice t[0]=RR, t[1]=MM, t[2]=DD
        if (!maPESEL()) return new int[0];
        return dataUrodzenia(getPESEL());
    }

    public String getDataUrodzeniaString() {
        if (!maPESEL()) return "brak";
        int[] dataUrodzenia = dataUrodzenia(PESEL);
        return String.format("%04d.%02d.%02d", dataUrodzenia[0], dataUrodzenia[1], dataUrodzenia[2]);
    }

    public int getWiek() {
        return obliczWiek();
    }

    public void getStan() {
        System.out.println("Imię: " + getImie());
        System.out.println("Nazwisko: " + getNazwisko());
        System.out.println("Płeć: " + getPlec());
        System.out.println("PESEL: " + getPESEL());
        System.out.println("Data urodzenia: " + getDataUrodzeniaString());
        System.out.println("Wiek: " + getWiek());
    }

    public void setImie(String imie) {
        this.imie = imie;
    }

    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;
    }

    public void setPESEL(String PESEL) {
        if (!czyPESELpoprawny(PESEL)) {
            System.out.println("numer PESEL jest nieprawidłowy. Nie zmieniam go");
        } else this.PESEL = PESEL;
    }


    // metody
    public int obliczWiek() {
        if (!maPESEL()) return 0;
        LocalDate dataUrodzenia = Data.toLocalData(dataUrodzenia(PESEL));
        return dataUrodzenia.until(LocalDate.now()).getYears();
    }

    public boolean czyPelnoletni() {
        return obliczWiek() >= 18;
    }

    public String pobierzRole() {
        return "Osoba";
    }

    public void setStrategiaWynagrodzenia(ObliczanieWynagrodzenia strategia) {
        if (strategia == null) {
            System.out.println("Strategia nie może być null. Nie zmieniam");
            return;
        }
        this.strategiaWynagrodzenia = strategia;
    }

    public int obliczWynagrodzenie() {
        return strategiaWynagrodzenia.obliczWynagrodzenie(this);
    }


}
