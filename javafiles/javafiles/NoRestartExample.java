public class NoRestartExample {
    public static void main(String[] args) {

        Thread t = new Thread(() -> System.out.println("Task complete."));

        t.start();
        try { t.join(); } catch (InterruptedException e) {}

        System.out.println("Is alive? " + t.isAlive()); // false

        try {
            t.start(); // This will throw!
        } catch (IllegalThreadStateException e) {
            System.out.println("Cannot restart a dead thread: " + e);
        }

        // Correct approach
        Thread t2 = new Thread(() -> System.out.println("New task running."));
        t2.start();
    }
}
