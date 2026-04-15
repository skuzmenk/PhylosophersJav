package waiter_solution;
import java.util.concurrent.Semaphore;

public class Table {
    private final Semaphore[] forks = new Semaphore[5];
    // Офіціант: дозволяє лише 4-м філософам одночасно торкатися виделок
    private final Semaphore waiter = new Semaphore(4);

    public Table() {
        for (int i = 0; i < forks.length; i++) {
            forks[i] = new Semaphore(1);
        }
    }

    public void takeForks(int right, int left) {
        try {
            waiter.acquire(); // Спочатку питаємо офіціанта
            forks[right].acquire();
            forks[left].acquire();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void releaseForks(int right, int left) {
        forks[right].release();
        forks[left].release();
        waiter.release(); // Кажемо офіціанту, що ми вийшли з-за столу
    }
}