import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.Month;
import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class MainTest {

    @Test
    void testCreazioneData() {
        OffsetDateTime data = Main.creaData();
        assertNotNull(data);
    }

    @Test
    void testAnno() {
        OffsetDateTime data = Main.creaData();
        assertEquals(2023, Main.getAnno(data));
    }

    @Test
    void testMese() {
        OffsetDateTime data = Main.creaData();
        assertEquals(Month.MARCH, Main.getMese(data));
    }

    @Test
    void testGiorno() {
        OffsetDateTime data = Main.creaData();
        assertEquals(1, Main.getGiorno(data));
    }

    @Test
    void testGiornoSettimana() {
        OffsetDateTime data = Main.creaData();
        assertEquals(DayOfWeek.WEDNESDAY, Main.getGiornoSettimana(data));
    }
}