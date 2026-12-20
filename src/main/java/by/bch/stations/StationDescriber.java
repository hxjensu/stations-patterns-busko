package by.bch.stations;

import java.util.Map;

/** Выдаёт короткое описание станции по зарегистрированному типу. */
public class StationDescriber {

    private static final Map<StationType, String> DESCRIPTIONS = Map.of(
            StationType.PASSENGER, "пассажирская станция, посадка и высадка",
            StationType.FREIGHT, "грузовая станция, погрузка и выгрузка",
            StationType.SORTING, "сортировочная станция, формирование составов",
            StationType.BORDER, "пограничная станция, таможенный контроль"
    );

    public String describe(Station station) {
        StationType type = station.getType();
        String description = type == null ? null : DESCRIPTIONS.get(type);
        if (description == null) {
            throw new IllegalArgumentException("Неизвестный тип");
        }
        return station.getName() + ": " + description;
    }
}
