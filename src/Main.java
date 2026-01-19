import java.time.OffsetDateTime;
import java.time.DayOfWeek;
import java.time.Month;

public class Main {

    public static OffsetDateTime creaData() {
        return OffsetDateTime.parse("2023-03-01T13:00:00Z");
    }

    public static int getAnno(OffsetDateTime data) {
        return data.getYear();
    }

    public static Month getMese(OffsetDateTime data) {
        return data.getMonth();
    }

    public static int getGiorno(OffsetDateTime data) {
        return data.getDayOfMonth();
    }

    public static DayOfWeek getGiornoSettimana(OffsetDateTime data) {
        return data.getDayOfWeek();
    }

    public static void main(String[] args) {
        OffsetDateTime data = creaData();

        System.out.println("Anno: " + getAnno(data));
        System.out.println("Mese: " + getMese(data));
        System.out.println("Giorno: " + getGiorno(data));
        System.out.println("Giorno della settimana: " + getGiornoSettimana(data));
    }
}