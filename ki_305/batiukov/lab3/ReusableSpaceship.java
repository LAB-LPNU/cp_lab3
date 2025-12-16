package ki_305.batiukov.lab3;

/**
 * Клас "Багаторазовий космічний корабель".
 * Розширює абстрактний Spaceship та реалізує інтерфейс Dockable.
 */
public class ReusableSpaceship extends Spaceship implements Dockable {

    private int flightCount;
    private double heatShieldIntegrity; // Від 0.0 до 1.0
    private boolean isDocked;

    /**
     * Конструктор багаторазового корабля.
     * @param name Назва
     * @param captain Ім'я капітана
     */
    public ReusableSpaceship(String name, String captain) {
        // Виклик конструктора батьківського класу
        super(name, 
              new Engine("Plasma Thruster", 5000), 
              new Crew(captain, 4), 
              new NavigationSystem("ISS"));
        
        this.flightCount = 0;
        this.heatShieldIntegrity = 1.0; // 100% цілісності
        this.isDocked = false;
        log("Створено багаторазовий корабель " + name);
    }

    /**
     * Реалізація методу інтерфейсу Dockable.
     */
    @Override
    public boolean dock() {
        if (isDocked) {
            log("Вже пристикований.");
            return false;
        }
        log("Ініціалізація процедури стикування...");
        isDocked = true;
        log("Стикування успішне.");
        return true;
    }

    /**
     * Реалізація методу інтерфейсу Dockable.
     */
    @Override
    public void undock() {
        if (!isDocked) {
            log("Помилка: Корабель не пристикований.");
            return;
        }
        log("Відстикування від станції...");
        isDocked = false;
        log("Відстикування завершено.");
    }

    /**
     * Перевизначений метод старту місії з перевіркою стану.
     */
    @Override
    public void startMission() {
        if (heatShieldIntegrity < 0.5) {
            System.out.println("УВАГА: Теплозахист пошкоджено! Запуск заборонено.");
            log("Спроба запуску з пошкодженим щитом.");
        } else {
            super.startMission();
            flightCount++;
            log("Політ номер " + flightCount + " почався.");
        }
    }

    /**
     * Метод посадки (знижує міцність щита).
     */
    public void land() {
        if (engine.isRunning()) {
            engine.stop();
        }
        log("Входження в атмосферу...");
        // Імітація зносу
        heatShieldIntegrity -= 0.2; 
        if (heatShieldIntegrity < 0) heatShieldIntegrity = 0;
        
        System.out.println("Корабель успішно приземлився.");
        log("Посадка успішна. Цілісність щита: " + (int)(heatShieldIntegrity * 100) + "%");
    }

    /**
     * Технічне обслуговування (відновлення).
     */
    public void refurbish() {
        heatShieldIntegrity = 1.0;
        log("Корабель відновлено та готовий до наступного польоту.");
        System.out.println("Технічне обслуговування завершено.");
    }

    /**
     * Реалізація абстрактного методу з батьківського класу.
     */
    @Override
    public void performManeuver() {
        log("Виконання маневру 'Орбітальний розворот' для багаторазового корабля.");
        System.out.println(name + " виконує складний орбітальний маневр.");
    }
}