import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MapThreadExample {
    public static void main(String[] args) throws InterruptedException {
        // Change between HashMap and ConcurrentHashMap here 👇
        //Map<Integer, String> map = new HashMap<>();   // Not thread-safe ❌
        Map<Integer, String> map = new ConcurrentHashMap<>(); // Thread-safe ✅

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                map.put(i, Thread.currentThread().getName());
            }
        };

        Thread t1 = new Thread(task, "Thread-1");
        Thread t2 = new Thread(task, "Thread-2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        // Print map size after threads finish
        System.out.println("Map size: " + map.size());

        // Print few values to see who wrote them
        for (int i = 0; i < 10; i++) {
            System.out.println(i + " => " + map.get(i));
        }
    }
}

