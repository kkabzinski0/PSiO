import java.io.Serializable;

public class Sala implements Serializable {
    private String numerSali;
    private boolean czyZajeta;


    public Sala() {
        numerSali = "brak";
        czyZajeta = false;
    }

    public Sala(String numerSali, boolean czyZajeta) {
        this.numerSali = numerSali;
        this.czyZajeta = czyZajeta;
    }

    public String getNumerSali() {
        return numerSali;
    }

    public boolean getCzyZajeta() {
        return czyZajeta;
    }

    public void getStan() {
        System.out.println("Numer Sali: " + getNumerSali());
        System.out.println("Czy sala zajęta: " + getCzyZajeta());
    }

    public void setNumerSali(String numerSali) {
        this.numerSali = numerSali;
    }

    public void setCzyZajeta(boolean czyZajeta) {
        this.czyZajeta = czyZajeta;
    }

    // metody
    public void zajmij() {
        this.czyZajeta = true;
    }

    public void zwolnij() {
        this.czyZajeta = false;
    }
}
