public class IsAliveExample {
    public static void main(String[] args) throws Exception {

        Thread worker = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Worker running... step " + i);
                try { Thread.sleep(500); } catch (InterruptedException e) {}
            }
        });

        worker.start();

        while (worker.isAlive()) {
            System.out.println("Main thread: still waiting...");
            try { Thread.sleep(300); } catch (InterruptedException e) {}
        }

        System.out.println("Main thread: worker is done, moving on.");
    }
}
