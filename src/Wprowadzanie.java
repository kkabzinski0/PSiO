import java.util.Scanner;

public class Wprowadzanie {

    public static Student wprowadzStudenta() {

        String[] osoba = wprowadzOsobe();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Podaj nr indeksu: ");
        String nrIndeksu = scanner.nextLine();

        System.out.println("Podaj kierunek studiów: ");
        String kierunekStudiow = scanner.nextLine();

        System.out.println("Podaj wydział: ");
        String wydzial = scanner.nextLine();

        System.out.println("Podaj liczbę zajęć tygodniowo: ");
        int lZajecTygodniowo = Integer.parseInt(scanner.nextLine());

        System.out.println("Podaj czy wyspany: ");
        boolean czyWyspany = Boolean.parseBoolean(scanner.nextLine());

        System.out.println("Podaj maksymalną ilość przedmiotów jaką może mieć: ");
        int maxPrzedmiotow = Integer.parseInt(scanner.nextLine());

        System.out.println("Ile przedmiotów chcesz przypisać studentowi?");
        int lp = Integer.parseInt(scanner.nextLine());
        Przedmiot[] przedmioty = new Przedmiot[lp];
        Student s = new Student(nrIndeksu, osoba[0], osoba[1], osoba[2], kierunekStudiow, wydzial, lZajecTygodniowo, czyWyspany, maxPrzedmiotow);
        for(int i=0;i<lp;i++) {
            s.dodajPrzedmiot(wprowadzPrzedmiot());
        }
        return s;
    }

    private static Przedmiot wprowadzPrzedmiot() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj nazwę przedmiotu: ");
        String nazwaPrzedmiotu = scanner.nextLine();

        System.out.println("Podaj ocenę końcową (jeśli brak to wpisz -1): ");
        int ocenaKoncowa =Integer.parseInt(scanner.nextLine());

        System.out.println("Podaj miejsce zajęć: ");
        String miejsceZajec = scanner.nextLine();

        return new Przedmiot(nazwaPrzedmiotu,ocenaKoncowa,miejsceZajec);
    }

    private static String[] wprowadzOsobe() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Podaj imię: ");
        String imie = scanner.nextLine();

        System.out.println("Podaj nazwisko: ");
        String nazwisko = scanner.nextLine();

        System.out.println("Podaj PESEL: ");
        String PESEL = scanner.nextLine();

        return new String[]{imie, nazwisko, PESEL};
    }

    private static String[] wprowadzPracownikaUczelni() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Podaj numer karty dostępu: ");
        String numerKarty = scanner.nextLine();

        System.out.println("Podaj date ważności karty: ");
        String dataWaznosciKarty = scanner.nextLine();

        System.out.println("Podaj wydział: ");
        String wydzial = scanner.nextLine();

        return new String[]{numerKarty, dataWaznosciKarty, wydzial};
    }

    public static Administrator wprowadzAdministratora() {
        String[] osoba = wprowadzOsobe();
        String[] pU = wprowadzPracownikaUczelni();
        Scanner scanner = new Scanner(System.in);


        System.out.println("Podaj stanowisko: ");
        String stanowisko = scanner.nextLine();

        System.out.println("Podaj pensję miesięczną: ");
        int pensjaMiesieczna = Integer.parseInt(scanner.nextLine());

        System.out.println("Podaj dział: ");
        String dzial = scanner.nextLine();

        Sala sala = wprowadzSale();

        return new Administrator(osoba[0], osoba[1], osoba[2], pU[0], pU[1], pU[2], sala, stanowisko, pensjaMiesieczna, dzial);
    }

    private static Sala wprowadzSale() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Podaj numer przypisanej sali: ");
        String numerSali = scanner.nextLine();

        System.out.println("Podaj czy zajęta: ");
        boolean czyZajeta = Boolean.parseBoolean(scanner.nextLine());

        return new Sala(numerSali, czyZajeta);
    }

    public static Wykladowca wprowadzWykladowce() {
        String[] osoba = wprowadzOsobe();
        String[] pU = wprowadzPracownikaUczelni();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Podaj specjalizacje: ");
        String specjalizacja = scanner.nextLine();

        System.out.println("Podaj stawkę godzinową: ");
        int stawkaGodzinowa = Integer.parseInt(scanner.nextLine());

        System.out.println("Podaj liczbę godzin tygodniowo: ");
        int lGodzinTygodniowo = Integer.parseInt(scanner.nextLine());

        System.out.println("Podaj czy miły: ");
        boolean czyMily = Boolean.parseBoolean(scanner.nextLine());

        System.out.println("Podaj wartość dorobku: ");
        int wartoscDorobku = Integer.parseInt(scanner.nextLine());

        Sala sala = wprowadzSale();
        return new Wykladowca(osoba[0], osoba[1], osoba[2], pU[0], pU[1], pU[2], sala, specjalizacja, stawkaGodzinowa, lGodzinTygodniowo, czyMily, wartoscDorobku);
    }
}
