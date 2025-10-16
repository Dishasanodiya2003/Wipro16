import java.util.Random;

class ColorDisplay implements Runnable {
    private String[] colors = {"white", "blue", "black", "green", "red", "yellow"};
    private Random random = new Random();

    @Override
    public void run() {
        Thread currentThread = Thread.currentThread();
        System.out.println("Thread Name: " + currentThread.getName());

        while (true) {
            int index = random.nextInt(colors.length);
            String color = colors[index];
            System.out.println(currentThread.getName() + " displays: " + color);
            if (color.equalsIgnoreCase("red")) {
                System.out.println(currentThread.getName() + " found red. Stopping!");
                break;
            }
            try {
                Thread.sleep(500); // Sleep for 0.5 seconds to see output clearly
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class ThreadDemo {
    public static void main(String[] args) {
        // Create Runnable object
        ColorDisplay colorTask = new ColorDisplay();

        // Create threads and set names
        Thread t1 = new Thread(colorTask, "Scooby");
        Thread t2 = new Thread(colorTask, "Shaggy");

        // Start threads
        t1.start();
        t2.start();
    }
}
