package by.bch.stations;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/** Проверка расширения программы по варианту 4. */
class BorderStationTest {
    @Test
    void borderStationHasExpectedDescription() {
        Station station = StationFactory.create(StationType.BORDER, "Учебная пограничная");
        assertEquals(StationType.BORDER, station.getType());
        assertEquals(6, station.getTracks());
        assertEquals("Учебная пограничная: пограничная станция, таможенный контроль",
                new StationDescriber().describe(station));
    }
}
