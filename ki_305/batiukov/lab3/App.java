package ki_305.batiukov.lab3;

/**
 * Головний клас для запуску та тестування програми Lab3.
 */
public class App {
    public static void main(String[] args) {
        // Створення багаторазового корабля
        ReusableSpaceship shuttle = new ReusableSpaceship("SpaceX Starship", "Elon");

        // 1. Перший політ
        shuttle.startMission();
        shuttle.performManeuver(); // Виклик абстрактного методу
        
        // 2. Стикування
        shuttle.dock();
        shuttle.undock();

        // 3. Посадка
        shuttle.land();
        shuttle.showStatus();

        // 4. Спроба другого польоту без ремонту (симуляція зносу)
        shuttle.land(); 
        shuttle.land(); // Ще раз садимо, щоб "добити" щит
        
        System.out.println("\n--- Спроба запуску на зношеному кораблі ---");
        shuttle.startMission(); // Має не запуститися

        // 5. Ремонт і успішний запуск
        System.out.println("\n--- Ремонт ---");
        shuttle.refurbish();
        shuttle.startMission();
        shuttle.stopMission();
    }
}