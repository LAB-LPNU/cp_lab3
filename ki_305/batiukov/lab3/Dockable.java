package ki_305.batiukov.lab3;

/**
 * Інтерфейс, що визначає можливість стикування космічного апарату.
 */
public interface Dockable {
    /**
     * Виконати стикування.
     * @return true, якщо стикування успішне
     */
    boolean dock();

    /**
     * Виконати розстикування.
     */
    void undock();
}
