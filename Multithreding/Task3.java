class PriorityThread implements Runnable {
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " started with priority: " + Thread.currentThread().getPriority());
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " prints: " + i);
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println(Thread.currentThread().getName() + " finished.");
    }
}

public class Task3 {
    public static void main(String[] args) {
        Thread t1 = new Thread(new PriorityThread(), "Thread-Max");
        Thread t2 = new Thread(new PriorityThread(), "Thread-Min");
        Thread t3 = new Thread(new PriorityThread(), "Thread-Norm");

        t1.setPriority(Thread.MAX_PRIORITY); // 10
        t2.setPriority(Thread.MIN_PRIORITY); // 1
        t3.setPriority(Thread.NORM_PRIORITY); // 5

        t1.start();
        t2.start();
        t3.start();
    }
}
