package concurrent_collection;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class MultiStageTour {
    private static final int NUM_TOURIST = 5;
    private static final int NUM_STAGES = 3;

    // Barrier for NUM_TOURIST, runs a "tour guide action" once all tourists arrive
    private static final CyclicBarrier barrier = new CyclicBarrier(NUM_TOURIST, () -> {
        System.out.println(">>> Tour guide gives explanation before moving to next stage <<<\n");
    });

    // Tourist class
    static class Tourist implements Runnable {
        private final int touristId;

        public Tourist(int touristId) {
            this.touristId = touristId;
        }

        @Override
        public void run() {
            for (int i = 0; i < NUM_STAGES; i++) {
                try {
                    System.out.println("Tourist " + touristId + " is exploring stage " + (i + 1));
                    Thread.sleep(1000 + (int)(Math.random() * 1000)); // simulate different speeds
                    System.out.println("Tourist " + touristId + " arrived at stage " + (i + 1));

                    // Wait until all tourists arrive at this stage
                    barrier.await();

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Tourist " + touristId + " was interrupted.");
                    return;
                } catch (BrokenBarrierException e) {
                    System.out.println("Barrier broken for Tourist " + touristId);
                    return;
                }
            }
        }
    }

    public static void main(String[] args) {
        // Start all tourist threads
        for (int i = 1; i <= NUM_TOURIST; i++) {
            new Thread(new Tourist(i), "TouristThread-" + i).start();
        }
    }
}
