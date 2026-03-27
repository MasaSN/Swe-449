public class Main {

    static class MyTask extends Thread {
        @Override
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println("Running...");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println("Interrupted!");
                    break;
                }
            }
            System.out.println("Thread stopped");
        }
    }

    public static void main(String[] args) throws Exception {
        MyTask t = new MyTask();
        t.start();

        Thread.sleep(3000);
        t.interrupt();
    }
}
