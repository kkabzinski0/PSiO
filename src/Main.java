import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Sala s101 = new Sala("101", false);
//
//        Student student1 = new Student("0101", "Jan", "Kowalski", "04281578258",
//                "Informatyka", "W4", 20, true, 5);
//        student1.dodajPrzedmiot("Programowanie", 5, "s. 101");
//        student1.dodajPrzedmiot("Analiza", "s. 205");
//
//
//        Student student = new Student("0202", "Bartosz", "Kowalski", "00310932615",
//                "Mechanika", "W11", 25, false, 5);
//        student.dodajPrzedmiot("Rysunek", 3, "s. 105");
//        student.dodajPrzedmiot("Budowa maszyn", "s. 245");
//
//        Wykladowca wykladowca = new Wykladowca("Anna", "Nowak", "90010112349",
//                "K123", "2027.06.30", "W4", s101, "Programowanie", 100, 10, true, 25);
//        Wykladowca wykladowca1 = new Wykladowca("Mariusz", "Nowak", "91071822879",
//                "K4523", "2027.07.30", "W4", s101, "Programowanie", 150, 30, true, 5);
//
//        Administrator admin = new Administrator("Piotr", "Lewandowski", "44051401359",
//                "K456", "2027.12.31", "W4", s101, "Referent", 5000, "Dziekanat");
//        Administrator admin1 = new Administrator("Adrian", "Krawczyk", "91091845214",
//                "K4256", "2027.12.31", "W4", s101, "Portier", 5000, "Budynek C-13");
//
//        Osoba[] osoby = {student1, student, wykladowca, wykladowca1, admin, admin1};

//        int suma = 0;
//        for (Osoba o : osoby) {
//            System.out.println("=== " + o.pobierzRole() + " ===");
//            o.getStan();                                   // polimorfizm
//            System.out.println("Wynagrodzenie: " + o.obliczWynagrodzenie());
//            suma += o.obliczWynagrodzenie();
//
//            if (o instanceof PracownikUczelni) {           // metoda tylko dla pracowników
//                PracownikUczelni p = (PracownikUczelni) o;
//                p.zajmijPrzypisanaSale();
//                System.out.println("Karta ważna: " + p.czyKartaWazna());
//            }
//            System.out.println();
//        }git
//        System.out.println("Suma wynagrodzeń: " + suma);
//
//        // administrator widzi ze wykladowca zjaal sale
//        System.out.println("Sala zajęta (widok admina): " + admin.getPrzypisanaSala().getCzyZajeta());
//        Baza.wyswietlDanePracownikow(osoby);
//        Baza.wyswietlDaneStudentow(osoby);
//        Baza.wyswietlDaneGrupyOsob(osoby, "PracownikUczelni");
//        Baza.wyswietlDaneGrupyOsob(osoby, Student.class);
//        Baza.wyswietlDaneWszystkich(osoby);
//        Baza.znajdzPoNazwisku(osoby, "Kowalski");
//        Baza.znajdzPoNrIndeksu(osoby, "0101");
//        Baza.znajdzPowyzejWartosciDorobku(osoby, 5);
//        Baza.znajdzAdministratoraPoStanowiskuPracy(osoby, "Portier");

//        System.out.println("\n=== Wynagrodzenia ===");
//        for (Osoba o : osoby) {
//            System.out.println(o.pobierzRole() + " " + o.getImie() + " " + o.getNazwisko() + ": " + o.obliczWynagrodzenie());
//        }
//        admin.setStrategiaWynagrodzenia(new WynagrodzenieZPremia(500));
//        System.out.println(admin.obliczWynagrodzenie());
//        // zmiana strategii w trakcie działania programu
//        System.out.println("\n=== Zmiana strategii dla admina (premia) ===");
//        System.out.println("Przed: " + admin.obliczWynagrodzenie());
//        admin.setStrategiaWynagrodzenia(new WynagrodzenieZPremia(50000));
//        System.out.println("Po: " + admin.obliczWynagrodzenie());
//        admin.setStrategiaWynagrodzenia(new WynagrodzeniePracownikaAdministracyjnego());
//        System.out.println("Powrót do poprzedniej: " + admin.obliczWynagrodzenie());

        Student student1 = new Student("0101", "Jan", "Kowalski", "04281578258",
                "Informatyka", "W4", 20, true, 5);
        student1.dodajPrzedmiot("Programowanie", 5, "s. 101");
        student1.dodajPrzedmiot("Analiza", "s. 205");


        Student student = new Student("0202", "Bartosz", "Abacki", "00310932615",
                "Mechanika", "W11", 25, false, 5);
        student.dodajPrzedmiot("Rysunek", 4, "s. 105");
        student.dodajPrzedmiot("Budowa maszyn", "s. 245");
        Administrator admin = new Administrator("Piotr", "Lewandowski", "44051401359",
                "K456", "2027.12.31", "W4", s101, "Referent", 5000, "Dziekanat");
        Student student2 = new Student("0303", "Krzysztof", "Bbacki", "08282419275", "Architektura","W5",20,true,5);
        student2.dodajPrzedmiot("Budowa maszyn", 4, "s.111");
        student2.dodajPrzedmiot("Algebra liniowa",2,"s.505");
        ArrayList<Osoba> osoby = new ArrayList<Osoba>();
        osoby.add(student1);
        osoby.add(student);
        osoby.add(admin);
        osoby.add(student2);
        Scanner scanner = new Scanner(System.in);
        int opcja = 0;
        while (opcja == 0) {
            System.out.println("Co chcesz zrobić? [1-5]");
            System.out.println("1. Dodać osoby do listy");
            System.out.println("2. Wyświetlenie danych wszystkich osób");
            System.out.println("3. Zaserializować wprowadzone dane");
            System.out.println("4. Odserializować wprowadzone dane");
            System.out.println("5. Zarządzaj stypendium");
            System.out.println("6. Posortuj");
            System.out.println("Jeśli chcesz wyjść, wpisz cokolwiek innego");
            opcja = Integer.parseInt(scanner.nextLine());
            while (opcja == 1) {
                int wybor = 0;
                System.out.println("Jaką osobę chcesz wprowadzić?");
                System.out.println("1. Student");
                System.out.println("2. Administrator");
                System.out.println("3. Pracownik Uczelni");
                wybor = Integer.parseInt(scanner.nextLine());
                if (wybor == 1) {
                    osoby.add(Wprowadzanie.wprowadzStudenta());
                }
                if (wybor == 2) {
                    osoby.add(Wprowadzanie.wprowadzAdministratora());
                }
                if (wybor == 3) {
                    osoby.add(Wprowadzanie.wprowadzWykladowce());
                }
                opcja = 0;
            }
            while (opcja == 2) {
                Osoba[] osobyTablica = osoby.toArray(new Osoba[0]);
                Baza.wyswietlDaneWszystkich(osobyTablica);
                opcja = 0;
            }
            while (opcja == 3) {
                FileOutputStream fileOutputStream = new FileOutputStream("osoby.ser");
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
                objectOutputStream.writeObject(osoby);
                System.out.println("Pomyślnie zaserializowano dane!");
                fileOutputStream.close();
                objectOutputStream.close();
                opcja = 0;
            }
            while (opcja == 4) {
                FileInputStream fileInputStream = new FileInputStream("osoby.ser");
                ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
                osoby = (ArrayList<Osoba>) objectInputStream.readObject();
                System.out.println("Pomyślnie odserializowano dane!");
                fileInputStream.close();
                objectInputStream.close();
                opcja = 0;
            }
            while(opcja == 5) {
                System.out.println("Wybierz którym studentem chcesz zarządzać:");
                int wybor = -1;
                boolean found = false;
                for (int i = 0; i < osoby.toArray().length; i++) {
                    if (osoby.get(i) instanceof Student s) {
                        found = true;
                        System.out.println(i + ". " + s.getImie() + " " + s.getNazwisko() + " " + s.getNrIndeksu());
                    }
                }
                if (!found) {
                    System.out.println("Brak studentów do zarządzania");
                    opcja = 0;
                    break;
                }
                wybor = Integer.parseInt(scanner.nextLine());
                Student s = (Student) osoby.get(wybor);
                System.out.println("Co chcesz zrobić?");
                System.out.println("1. Obliczyć stypendium");
                System.out.println("2. Zmienić strategię obliczania stypendium");
                wybor = Integer.parseInt(scanner.nextLine());
                if (wybor == 1) {
                    System.out.println("Kwota stypendium: " + s.obliczStypendium());
                }
                if (wybor == 2) {
                    System.out.println("Wybierz odpowiednią strategię:");
                    System.out.println("1. Stała kwota");
                    System.out.println("2. Obliczanie na podstawie średniej");
                    wybor = Integer.parseInt(scanner.nextLine());
                    if (wybor == 1) {
                        s.setStrategiaStypendium(new ZwykleStypendium());
                        System.out.println("Strategia zmeiniona na domyślną");
                    }
                    if (wybor == 2) {
                        s.setStrategiaStypendium(new StypendiumSrednia());
                        System.out.println("Strategia zmeiniona na obliczanie na podstawie średniej");

                    }
                }
                opcja = 0;
            }
            while(opcja == 6) {
                System.out.println("Po czym chcesz posortować?");
                System.out.println("1. Po nazwisku");
                System.out.println("2. Po średniej");
                int wybor = -1;
                wybor = Integer.parseInt(scanner.nextLine());
                if(wybor == 1) {
                    System.out.println("Którą tablicę chcesz posortować?");
                    System.out.println("1. Tablice osób");
                    System.out.println("2. Tablice tylko studentów");
                    wybor = Integer.parseInt(scanner.nextLine());
                    if(wybor == 1) {
                        osoby.sort(new Sortuj.SortujPoNazwisku());
                        Baza.wyswietlDaneWszystkich(osoby.toArray(new Osoba[0]));
                    }
                    if(wybor == 2) {
                        ArrayList<Student> studenci = Baza.stworzTabliceStudentow(osoby.toArray(new Osoba[0]));
                        studenci.sort(new Sortuj.SortujPoNazwisku());
                        Baza.wyswietlDaneStudentow(studenci.toArray(new Student[0]));
                    }
                    wybor = -1;
                }
                else if(wybor == 2) {
                    ArrayList<Student> studenci = Baza.stworzTabliceStudentow(osoby.toArray(new Osoba[0]));
                    studenci.sort(new Sortuj.SortujPoSredniej());
                    Baza.wyswietlDaneStudentow(studenci.toArray(new Student[0]));
                    wybor = -1;
                }
                opcja = 0;
            }
        }

//
//        System.out.println(student1.obliczStypendium());
//
//        student1.setStrategiaStypendium();
//        System.out.println(student.obliczStypendium());
    }
}