import java.util.Comparator;

public class Sortuj {
    public static class SortujPoNazwisku implements Comparator<Osoba> {

        @Override
        public int compare(Osoba o1, Osoba o2) {
            return o1.getNazwisko().compareTo(o2.getNazwisko());
        }
    }
    public static class SortujPoSredniej implements Comparator<Student> {
        @Override
        public int compare(Student s1, Student s2) {
            if(s1.getSrednia() < s2.getSrednia()) {
                return -1;
            }
            if(s1.getSrednia()>s2.getSrednia()) {
                return 1;
            }
            return 0;
        }
    }

}
