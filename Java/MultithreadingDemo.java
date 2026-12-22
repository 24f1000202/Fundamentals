import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MultithreadingDemo {

    private static int waterCount = 0; // shared by all worker threads
    private static volatile boolean isDone = false; // changes are visible across threads

    public static void main(String[] args) throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(3); // limits work to three threads

        for (int i = 0; i < 100; i++) {
            pool.execute(MultithreadingDemo::countWatering);
        }

        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);
        isDone = true;

        System.out.println("Watered " + waterCount + " times, done: " + isDone);
    }

    // synchronization stops threads from updating watercount at the same time
    private static synchronized void countWatering() {
        int step = 1; // this local copy belongs only to the current thread
        waterCount += step;
    }

    /* The same thing as a synchronized block:
     *   synchronized (MultithreadingDemo.class) {
     *       waterCount++;
     *   }
     */
}

/* output
Watered 100 times, done: true
 */