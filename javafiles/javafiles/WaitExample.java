public class WaitExample {
    public static void main(String[] args) throws Exception {

        Object lock = new Object();

        Thread t = new Thread(() -> {
            synchronized (lock) {
                try {
                    System.out.println("Waiting...");
                    lock.wait();
                } catch (InterruptedException e) {
                    System.out.println("Interrupted during wait!");
                }
            }
        });

        t.start();
        Thread.sleep(1000);
        t.interrupt();
    }
}
