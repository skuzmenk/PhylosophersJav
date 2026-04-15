public class Philosopher extends Thread {
    private final Table table;
    private final int firstFork, secondFork;
    private final int id;

    public Philosopher(int id, Table table) {
        this.id = id;
        this.table = table;

        // Пункт 2: Зміна порядку виделок для запобігання дедлоку
        if (id == 4) {
            // Останній філософ спочатку бере ліву (id+1)%5, потім праву (id)
            this.firstFork = (id + 1) % 5;
            this.secondFork = id;
        } else {
            // Всі інші: спочатку праву (id), потім ліву (id+1)%5
            this.firstFork = id;
            this.secondFork = (id + 1) % 5;
        }
        start();
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Філософ " + id + " думає (" + (i + 1) + ")");
            table.getFork(firstFork);
            table.getFork(secondFork);

            System.out.println("Філософ " + id + " їсть (" + (i + 1) + ")");

            table.putFork(secondFork);
            table.putFork(firstFork);
        }
    }
}