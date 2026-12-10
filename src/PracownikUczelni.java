import java.io.Serializable;
import java.time.LocalDate;

public abstract class PracownikUczelni extends Osoba implements Serializable {
    private String numerKarty;
    private String dataWaznosciKarty;
    private String wydzial;
    private Sala przypisanaSala;

    public PracownikUczelni() {
        super();
        numerKarty = "brak";
        dataWaznosciKarty = "brak";
        wydzial = "brak";
        przypisanaSala = new Sala();
    }

    public PracownikUczelni(String imie, String nazwisko, String PESEL, String numerKarty, String dataWaznosciKarty, String wydzial, Sala przypisanaSala) {
        super(imie, nazwisko, PESEL);
        this.numerKarty = numerKarty;
        if (!Data.czyDataPoprawna(Data.DataRRMMDD(dataWaznosciKarty))) {
            System.out.println("Nieprawidłowa data. Ustawiam jako brak");
            this.dataWaznosciKarty = "brak";
        } else this.dataWaznosciKarty = dataWaznosciKarty;
        this.wydzial = wydzial;
        if (przypisanaSala == null) this.przypisanaSala = new Sala();
        else this.przypisanaSala = przypisanaSala;

    }


    public String getNumerKarty() {
        return numerKarty;
    }

    public String getWydzial() {
        return wydzial;
    }

    public String getDataWaznosciKarty() {
        return dataWaznosciKarty;
    }

    public Sala getPrzypisanaSala() {
        return przypisanaSala;
    }

    @Override
    public void getStan() {
        super.getStan();
        System.out.println("Numer karty: " + getNumerKarty());
        System.out.println("Data ważności karty: " + getDataWaznosciKarty());
        System.out.println("Wydział: " + getWydzial());
        przypisanaSala.getStan();
    }

    public void setNumerKarty(String numerKarty) {
        this.numerKarty = numerKarty;
    }

    public void setDataWaznosciKarty(String dataWaznosciKarty) {
        int[] d = Data.DataRRMMDD(dataWaznosciKarty);
        if (!Data.czyDataPoprawna(d)) {
            System.out.println("Data niepoprawna. Nie zmieniam.");
            return;
        }
        this.dataWaznosciKarty = dataWaznosciKarty;
    }

    public void setWydzial(String wydzial) {
        this.wydzial = wydzial;
    }

    public void setPrzypisanaSala(Sala przypisanaSala) {
        if (przypisanaSala != null) this.przypisanaSala = przypisanaSala;
        else this.przypisanaSala = new Sala();
    }
    // metody

    public boolean czyKartaWazna() {
        LocalDate d = Data.toLocalData(dataWaznosciKarty);
        return d != null && d.isAfter(LocalDate.now());
    }

    public void zajmijPrzypisanaSale() {
        przypisanaSala.zajmij();
    }

    public void zwolnijPrzypisanaSale() {
        przypisanaSala.zwolnij();
    }
}
