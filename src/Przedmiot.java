import java.io.Serializable;

public class Przedmiot implements Serializable {
    private String nazwa;
    private int ocenaKoncowa;
    private String miejsceZajec;

    public Przedmiot() {
        nazwa = "brak";
        ocenaKoncowa = -1;
        miejsceZajec = "brak";
    }

    public Przedmiot(String nazwa, int ocenaKoncowa, String miejsceZajec) {
        this.nazwa = nazwa;
        if (ocenaKoncowa == -1 || (ocenaKoncowa >= 2 && ocenaKoncowa <= 5)) {
            this.ocenaKoncowa = ocenaKoncowa;
        } else {
            System.out.println("Ocena końcowa musi być z zakresu 2-5. Ustawiam -1 (brak oceny).");
            this.ocenaKoncowa = -1;
        }
        this.miejsceZajec = miejsceZajec;
    }

    public Przedmiot(String nazwa, String miejsceZajec) {
        this(nazwa, -1, miejsceZajec);
    }

    public String getNazwa() {
        return nazwa;
    }

    public int getOcenaKoncowa() {
        return ocenaKoncowa;
    }

    public String getMiejsceZajec() {
        return miejsceZajec;
    }

    public void getStan() {
        System.out.println("Nazwa przedmiotu: " + getNazwa());
        System.out.println("Ocena końcowa: " + getOcenaKoncowa());
        System.out.println("Miejsce zajęć: " + getMiejsceZajec());
        System.out.println("Czy zdany: " + czyZdany());
    }

    public void setNazwa(String nazwa) {
        this.nazwa = nazwa;
    }

    public void setOcenaKoncowa(int ocenaKoncowa) {
        if (ocenaKoncowa >= 2 && ocenaKoncowa <= 5) this.ocenaKoncowa = ocenaKoncowa;
        else {
            System.out.println("Ocena może być z zakresu od 2 do 5. Nie zmieniam");
        }
    }

    public void setMiejsceZajec(String miejsceZajec) {
        this.miejsceZajec = miejsceZajec;
    }

    // metody
    public boolean czyZdany() {
        return ocenaKoncowa > 2;
    }
}
