public class IsAliveVsJoinExample {
    public static void main(String[] args) throws Exception {

        Thread task = new Thread(() -> {
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            System.out.println("Task finished.");
        });

        task.start();

        // Using isAlive()
        while (task.isAlive()) {
            System.out.println("Doing other work while waiting...");
            try { Thread.sleep(300); } catch (InterruptedException e) {}
        }

        // Alternative:
        // task.join();

        System.out.println("Continuing after task.");
    }
}
