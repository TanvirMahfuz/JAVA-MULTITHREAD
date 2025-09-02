package executor;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutorServiceDemo {
    public static void main(String[] args) {
        try (ScheduledExecutorService service = Executors.newScheduledThreadPool(5)) {
            service.scheduleAtFixedRate(new Task(1), 1000, 2000, TimeUnit.MILLISECONDS);

            try {
                if(!service.awaitTermination(5, TimeUnit.SECONDS)) {
                    service.shutdownNow();
                }
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
                service.shutdownNow();
            }
        }
    }
}
