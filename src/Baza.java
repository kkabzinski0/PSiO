import java.util.ArrayList;

public class Baza {
    public static void wyswietlDaneWszystkich(Osoba[] baza) {
        System.out.println("--- Dane pracowników i studentów ---\n");
        for (Osoba o : baza) {
            o.getStan();
            System.out.println();
            System.out.println("---");
        }
    }

    public static void wyswietlDanePracownikow(Osoba[] baza) {
        System.out.println("-- Dane pracowników --\n");
        for (Osoba o : baza) {
            if (o instanceof PracownikUczelni p) {
                p.getStan();
                System.out.println();
            }
        }
    }

    public static ArrayList<Student> wyswietlDaneStudentow(Osoba[] baza) {
        System.out.println("-- Dane studentow --\n");
        ArrayList<Student> studenci = new ArrayList<Student>();
        for (Osoba o : baza) {
            if (o instanceof Student s) {
                s.getStan();
                System.out.println();
                studenci.add(s);
            }
        }
        return studenci;
    }
    public static ArrayList<Student> stworzTabliceStudentow(Osoba[] baza) {
        ArrayList<Student> studenci = new ArrayList<Student>();
        for (Osoba o : baza) {
            if (o instanceof Student s) {
                studenci.add(s);
            }
        }
        return studenci;
    }


    public static void wyswietlDaneGrupyOsob(Osoba[] baza, String rodzaj) {
        System.out.println("-- Dane " + rodzaj + " --\n");
        for (Osoba o : baza) {
            if (o instanceof Student s && rodzaj.equals("Student")) { // student
                s.getStan();
                System.out.println();
            } else if (o instanceof PracownikUczelni p && rodzaj.equals("PracownikUczelni")) { //pracownikuczleni
                p.getStan();
                System.out.println();
            } else if (!(rodzaj.equals("Student") || rodzaj.equals("PracownikUczelni"))) { // osoba
                o.getStan();
                System.out.println();
            }
        }

    }

    public static void wyswietlDaneGrupyOsob(Osoba[] baza, Class<? extends Osoba> rodzaj) {
        System.out.println("-- Dane " + rodzaj.getName() + " --\n");
        for (Osoba o : baza) {
            if (rodzaj.isInstance(o)) {
                o.getStan();
                System.out.println();
            }
        }
    }

    public static void znajdzPoNazwisku(Osoba[] baza, String nazwisko) {
        System.out.println("Dane osób o nazwisku: " + nazwisko + "\n");
        for (Osoba o : baza) {
            if (nazwisko.equals(o.getNazwisko())) {
                o.getStan();
                System.out.println("---");
            }
        }
    }

    public static void znajdzPoNrIndeksu(Osoba[] baza, String nrIndeksu) {
        System.out.println("Dane osoby o indeksie: " + nrIndeksu + "\n");
        for (Osoba o : baza) {
            if (o instanceof Student s) {
                if (nrIndeksu.equals(s.getNrIndeksu())) {
                    s.getStan();
                    System.out.println("---");
                }
            }
        }
    }

    public static void znajdzPowyzejWartosciDorobku(Osoba[] baza, int minWartoscDorobku) {
        System.out.println("Wykładowcy o wartości dorobku powyżej: " + minWartoscDorobku + "\n");
        for (Osoba o : baza) {
            if (o instanceof Wykladowca w) {
                if (w.getWartoscDorobku() > minWartoscDorobku) {
                    w.getStan();
                    System.out.println("---");
                }
            }
        }
    }

    public static void znajdzAdministratoraPoStanowiskuPracy(Osoba[] baza, String zajmowaneStanowisko) {
        System.out.println("Pracownik administracyjny pracujący na stanowisku: " + zajmowaneStanowisko + "\n");
        for (Osoba o : baza) {
            if (o instanceof Administrator a) {
                if (zajmowaneStanowisko.equals(a.getStanowisko())) {
                    a.getStan();
                    System.out.println("---");
                }
            }
        }
    }
}
