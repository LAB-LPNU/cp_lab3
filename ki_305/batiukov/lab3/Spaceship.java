package ki_305.batiukov.lab3;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

// --- Допоміжні класи (Engine, Crew, NavigationSystem) залишаються майже без змін ---

/**
 * Клас, що представляє двигун.
 */
class Engine {
    private String type;
    private int power;
    private boolean isRunning;

    public Engine(Engine engine) {
        this.type = engine.type;
        this.power = engine.power;
        this.isRunning = engine.isRunning;
    }

    public Engine(String type, int power) {
        this.type = type;
        this.power = power;
        this.isRunning = false;
    }

    public void start() { if (!isRunning) isRunning = true; }
    public void stop() { if (isRunning) isRunning = false; }
    public boolean isRunning() { return isRunning; }
    
    @Override
    public String toString() {
        return "Engine{type='" + type + "', power=" + power + ", isRunning=" + isRunning + "}";
    }
}

/**
 * Клас, що представляє екіпаж.
 */
class Crew {
    private String captain;
    private int members;

    public Crew(Crew crew) {
        this.captain = crew.captain;
        this.members = crew.members;
    }

    public Crew(String captain, int members) {
        this.captain = captain;
        this.members = members;
    }

    public void addMember() { members++; }
    public void removeMember() { if (members > 0) members--; }

    @Override
    public String toString() {
        return "Crew{captain='" + captain + "', members=" + members + "}";
    }
}

/**
 * Клас навігаційної системи.
 */
class NavigationSystem {
    private String destination;
    private boolean autopilotEnabled;

    public NavigationSystem(NavigationSystem ns) {
        this.destination = ns.destination;
        this.autopilotEnabled = ns.autopilotEnabled;
    }

    public NavigationSystem(String destination) {
        this.destination = destination;
        this.autopilotEnabled = false;
    }

    public void enableAutopilot() { autopilotEnabled = true; }
    public void disableAutopilot() { autopilotEnabled = false; }

    @Override
    public String toString() {
        return "NavigationSystem{destination='" + destination + "', autopilot=" + autopilotEnabled + "}";
    }
}

// --- Основний Абстрактний Клас ---

/**
 * Абстрактний клас космічного корабля.
 * Базовий клас для Lab 3.
 */
public abstract class Spaceship {
    // Змінено на protected для доступу з класу-спадкоємця
    protected String name;
    protected Engine engine;
    protected Crew crew;
    protected NavigationSystem navigation;

    /**
     * Метод для логування (тепер protected).
     */
    protected void log(String message) {
        try (FileWriter writer = new FileWriter("spaceship_log.txt", true)) {
            writer.write(LocalDateTime.now() + " - " + message + "\n");
        } catch (IOException e) {
            System.out.println("Помилка запису у файл: " + e.getMessage());
        }
    }

    public Spaceship(String name, Engine engine, Crew crew, NavigationSystem navigation) {
        this.name = name;
        this.engine = new Engine(engine);
        this.crew = new Crew(crew);
        this.navigation = new NavigationSystem(navigation);
        log("Створено абстрактний корабель: " + name);
    }

    public Spaceship(String name) {
        this(name, new Engine("Standard Ion", 1000), new Crew("Unknown", 0), new NavigationSystem("Orbit"));
    }

    /**
     * Абстрактний метод, який повинен бути реалізований у підкласі.
     * Виконує специфічний маневр для типу корабля.
     */
    public abstract void performManeuver();

    public void startMission() {
        engine.start();
        log("Місія розпочата (базовий метод).");
    }

    public void stopMission() {
        engine.stop();
        log("Місія завершена.");
    }

    public void showStatus() {
        System.out.println(this.toString());
        log("Перегляд статусу.");
    }

    @Override
    public String toString() {
        return String.format("Spaceship: %s | %s | %s | %s", name, engine, crew, navigation);
    }
}