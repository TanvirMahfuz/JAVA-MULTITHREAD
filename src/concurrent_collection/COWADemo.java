package concurrent_collection;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

public class COWADemo {
    public static void main(String[] args) {
        Simulation simulation = new Simulation();
        simulation.simulate();
    }
}

class ReadTask implements Runnable {
    private final List<Integer> list;

    public ReadTask(List<Integer> list) {
        this.list = list;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(1000); // read every 1s
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
            System.out.println(Thread.currentThread().getName() + " READ: " + list);
        }
    }
}

class WriteTask implements Runnable {
    private final List<Integer> list;
    private final Random random = new Random();

    public WriteTask(List<Integer> list) {
        this.list = list;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(1200); // write every 1.2s
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
            int index = random.nextInt(list.size());
            int newValue = random.nextInt(10);
            list.set(index, newValue);
            System.out.println(Thread.currentThread().getName()
                    + " WROTE: index=" + index + ", value=" + newValue);
        }
    }
}

class Simulation {
    private final List<Integer> list;

    public Simulation() {
        this.list = new CopyOnWriteArrayList<>();
        this.list.addAll(Arrays.asList(0,0,0,0,0,0,0,0,0,0));
    }

    public void simulate() {
        Thread writer1 = new Thread(new WriteTask(this.list), "Writer-1");
        Thread writer2 = new Thread(new WriteTask(this.list), "Writer-2");
        Thread writer3 = new Thread(new WriteTask(this.list), "Writer-3");
        Thread reader  = new Thread(new ReadTask(this.list), "Reader");

        writer1.start();
        writer2.start();
        writer3.start();
        reader.start();
    }
}
