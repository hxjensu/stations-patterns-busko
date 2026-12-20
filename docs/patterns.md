# Диаграммы классов — вариант 4

## Factory — простая фабрика

```mermaid
classDiagram
    class Main {
        +main(String[] args) void$
    }
    class StationFactory {
        +create(StationType type, String name) Station$
    }
    class Station {
        -String name
        -StationType type
        -int tracks
        +Station(String name, StationType type, int tracks)
        +getName() String
        +getType() StationType
        +getTracks() int
    }
    class StationType {
        <<enumeration>>
        PASSENGER
        FREIGHT
        SORTING
        BORDER
    }
    Main ..> StationFactory : Клиент вызывает create
    StationFactory ..> Station : Фабрика создаёт продукт
    StationFactory ..> StationType : Выбор по типу
    Station --> StationType : Тип станции
```

**Роли:** Main — клиент; StationFactory — фабрика; Station — продукт; StationType — параметр выбора. Фабрика скрывает конструктор и выбор стандартного числа путей. В программе это простая фабрика, а не отдельная иерархия создателей GoF Factory Method.

## Observer — наблюдатель

```mermaid
classDiagram
    class Main {
        +main(String[] args) void$
    }
    class StationRegistry {
        -List~Station~ stations
        -List~StationListener~ listeners
        +subscribe(StationListener listener) void
        +add(Station station) void
        +getStations() List~Station~
    }
    class StationListener {
        <<interface>>
        +stationAdded(Station station) void
    }
    class Station {
        -String name
        -StationType type
        -int tracks
        +getName() String
        +getType() StationType
        +getTracks() int
    }
    Main ..> StationRegistry : Клиент подписывается
    Main ..> StationListener : Лямбда реализует интерфейс
    StationRegistry "1" o-- "0..*" StationListener : Издатель уведомляет подписчиков
    StationRegistry "1" o-- "0..*" Station : Хранит станции
    StationListener ..> Station : Получает событие
```

**Роли:** StationRegistry — издатель; StationListener — интерфейс подписчика; переданная в Main лямбда — конкретный подписчик, Station — объект события. При вызове add станция сначала добавляется в список, затем каждый подписчик получает stationAdded(station).
