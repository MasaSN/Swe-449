public class SleepExample {
    public static void main(String[] args) throws Exception {

        Thread t = new Thread(() -> {
            try {
                System.out.println("Sleeping...");
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                System.out.println("Interrupted during sleep!");
            }
        });

        t.start();
        Thread.sleep(1000);
        t.interrupt();
    }
}
