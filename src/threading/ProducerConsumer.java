package threading;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ProducerConsumer {
    public static void main(String[] args) {
        Worker worker = new Worker(5,0);
        Thread producer = new Thread(()->{
            try{
                worker.produce();
            }catch (InterruptedException e){
                System.out.println(e.getMessage());
            }
        });

        Thread consumer = new Thread(()->{
            try{
                worker.consume();
            }catch (InterruptedException e){
                System.out.println(e.getMessage());
            }
        });
        producer.start();
        consumer.start();
    }
}
class Worker {

    private int sequence = 0;
    private final Integer top;
    private final Integer bottom;
    private final LinkedList<Integer> container;
    private final Object lock = new Object();
    public Worker(Integer top,Integer bottom) {
        this.top = top;
        this.bottom = bottom;
        this.container = new LinkedList<>();
    }

    public void produce() throws InterruptedException {
        synchronized (lock){
            while (true){
                if (container.size() == top){
                    System.out.println("container is full. waiting for items to be removed...");
                    lock.wait();

                }else {
                    System.out.println("added to the container.");
                    container.add(sequence++);
                    lock.notify();
                }
                Thread.sleep(350);
            }
        }
    }

    public void consume() throws InterruptedException {
        synchronized (lock){
            while (true){
                if (container.size() ==bottom){
                    System.out.println("container is empty. waiting for items to be removed...");
                    lock.wait();
                } else {
                    System.out.println(container.removeFirst()+"removed from the container.");
                    lock.notify();
                }
                Thread.sleep(350);
            }

        }
    }

}