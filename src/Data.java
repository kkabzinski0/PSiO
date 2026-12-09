import java.time.LocalDate;

public class Data {
    public static boolean czyDataPoprawna(int rok, int miesiac, int dzien) {
        if (rok < 1) return false;
        try {
            LocalDate.of(rok, miesiac, dzien);
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    public static boolean czyDataPoprawna(int[] data) {
        if (data.length < 3 || data[0] < 1) return false;
        try {
            LocalDate.of(data[0], data[1], data[2]);
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    public static boolean czyFormatDatyPoprawny(String data) {
        if (data.length() != 8) {
            return false;
        }
        for (int i = 0; i < data.length(); i++) {
            if (data.charAt(i) < '0' || data.charAt(i) > '9') {
                return false;
            }
        }
        return true;
    }

    public static int[] DataRRMMDD(String data) { // wymagany format RRRR.MM.DD;
        LocalDate d = toLocalData(data);
        if (d == null) return new int[0];
        return new int[]{d.getYear(), d.getMonthValue(), d.getDayOfMonth()};
    }

    public static LocalDate toLocalData(String data) { // wymagany format RRRR.MM.DD;

        data = data.replace(".", "");
        if (!czyFormatDatyPoprawny(data)) {
            System.out.println("Nieprawidłowy format daty. Zwracam null");
            return null;
        }

        int rok = Integer.parseInt(data.substring(0, 4));
        int miesiac = Integer.parseInt(data.substring(4, 6));
        int dzien = Integer.parseInt(data.substring(6, 8));
        if (!czyDataPoprawna(rok, miesiac, dzien)) {
            System.out.println("Nieprawidłowa data. Zwracam null");
            return null;
        }
        return LocalDate.of(rok, miesiac, dzien);
    }

    public static LocalDate toLocalData(int[] data) { // wymagany format RRRR.MM.DD;
        if (!czyDataPoprawna(data)) {
            System.out.println("Niepoprawna data. Zwracam null");
            return null;
        }
        int rok = data[0];
        int miesiac = data[1];
        int dzien = data[2];
        if (!czyDataPoprawna(rok, miesiac, dzien)) {
            System.out.println("Niepoprawna data. Zwracam null");
            return null;
        }

        return LocalDate.of(rok, miesiac, dzien);
    }
}
