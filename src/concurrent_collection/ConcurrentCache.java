package concurrent_collection;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentCache {

    // Thread-safe cache using ConcurrentHashMap
    private static final Map<String, String> cache = new ConcurrentHashMap<>();

    public static void main(String[] args) {
        // Start 10 threads
        for (int i = 0; i < 10; i++) {
            final int threadNum = i;

            Thread t = new Thread(() -> {
                String key = "key@" + threadNum;

                // Each thread accesses the same key multiple times
                for (int j = 0; j < 3; j++) {
                    try {
                        String value = getCachedValue(key);
                        System.out.println(Thread.currentThread().getName()
                                + " -> key: " + key + " | value: " + value);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt(); // restore interrupt flag
                        System.err.println("Thread interrupted: " + e.getMessage());
                    }
                }
            });

            t.start(); // <-- IMPORTANT: start the thread
        }
    }

    /**
     * Returns a cached value for the given key.
     * If the value is not present, compute it atomically and store it in the cache.
     */
    private static String getCachedValue(final String key) throws InterruptedException {
        // computeIfAbsent ensures only one thread computes the value for a given key
        return cache.computeIfAbsent(key, k -> {
            try {
                return compute(k);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e); // wrap checked exception
            }
        });
    }

    /**
     * Simulates an expensive computation (like DB call or API request).
     */
    private static String compute(String key) throws InterruptedException {
        System.out.println("Computing value for " + key + " (not present in cache)...");
        Thread.sleep(500); // simulate expensive operation
        return "value for " + key;
    }
}
