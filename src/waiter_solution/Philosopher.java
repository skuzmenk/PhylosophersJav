package waiter_solution;

public class Philosopher extends Thread {
    private final Table table;
    private final int id, rightFork, leftFork;

    public Philosopher(int id, Table table) {
        this.id = id;
        this.table = table;
        this.rightFork = id;
        this.leftFork = (id + 1) % 5;
        start();
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Філософ " + id + " думає...");
            table.takeForks(rightFork, leftFork);

            System.out.println("Філософ " + id + " їсть (" + (i + 1) + ")");

            table.releaseForks(rightFork, leftFork);
        }
    }
}