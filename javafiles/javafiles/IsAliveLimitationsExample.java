public class IsAliveLimitationsExample {
    public static void main(String[] args) throws Exception {

        Thread t = new Thread(() -> {
            try { Thread.sleep(2000); } catch (InterruptedException e) {}
        });

        t.start();
        Thread.sleep(500);

        System.out.println("isAlive(): " + t.isAlive());
        System.out.println("getState(): " + t.getState());

        // Better polling
        while (t.isAlive()) {
            Thread.sleep(200);
        }

        // Best approach
        t.join();

        System.out.println("Thread finished.");

        // Dangerous pattern
        if (t.isAlive()) {
            t.interrupt();
        }
    }
}
