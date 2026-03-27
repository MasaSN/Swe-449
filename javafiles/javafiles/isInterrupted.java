public class Worker extends Thread {
    public void run() {

        while (!isInterrupted()) {
            System.out.println("Worker: I am still processing data...");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {

                interrupt();
            }
        }
        System.out.println("Worker: I've been interrupted! Cleaning up and exiting...");
    }

    public static void main(String[] args) throws InterruptedException {
        Worker thread = new Worker();
        thread.start();

        Thread.sleep(500);

        System.out.println("Main: Time to stop the worker.");
        thread.interrupt();

        System.out.println("Main: Is worker interrupted? " + thread.isInterrupted());
    }
}