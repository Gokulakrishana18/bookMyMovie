import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MapThreadExample21 {
    public static void main(String[] args) throws InterruptedException {
        // Try switching between these two:
         Map<Integer, String> map = new HashMap<>();   // ❌ Not thread-safe
       // Map<Integer, String> map = new ConcurrentHashMap<>(); // ✅ Thread-safe

        int threads = 10;       // More threads
        int inserts = 10000;    // More inserts per thread

        Thread[] workers = new Thread[threads];

        Runnable task = () -> {
            for (int i = 0; i < inserts; i++) {
                map.put(i, Thread.currentThread().getName());
            }
        };

        // Start multiple threads
        for (int i = 0; i < threads; i++) {
            workers[i] = new Thread(task, "Thread-" + i);
            workers[i].start();
        }

        // Wait for all threads to finish
        for (int i = 0; i < threads; i++) {
            workers[i].join();
        }

        // Expected size = inserts (10000)
        System.out.println("Map size = " + map.size());
    }
}
