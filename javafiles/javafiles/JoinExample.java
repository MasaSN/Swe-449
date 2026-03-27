public class JoinExample {
    public static void main(String[] args) throws Exception {

        Thread worker = new Thread(() -> {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                System.out.println("Worker interrupted");
            }
        });

        Thread t = new Thread(() -> {
            try {
                System.out.println("Waiting for worker...");
                worker.join();
                System.out.println("Worker finished");
            } catch (InterruptedException e) {
                System.out.println("Interrupted during join!");
            }
        });

        worker.start();
        t.start();

        Thread.sleep(1000);
        t.interrupt();
    }
}
