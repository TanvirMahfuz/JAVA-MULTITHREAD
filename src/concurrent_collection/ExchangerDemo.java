package concurrent_collection;

import java.util.concurrent.Exchanger;
import java.util.concurrent.Executors;

public class ExchangerDemo {
    public static void main(String[] args) {
        Exchanger<Integer> exchanger = new Exchanger<>();
        Thread one = new Thread(new FirstThread(exchanger));
        Thread two = new Thread(new SecondThread(exchanger));
        one.start();
        two.start();
    }
}

class FirstThread implements Runnable {
    private final Exchanger<Integer> exchanger;
    public FirstThread(Exchanger<Integer> exchanger) {
        this.exchanger = exchanger;
    }
    @Override
    public void run() {
        int dataToSend = 10;
        try {
            System.out.println("First Thread is Sending data...." + dataToSend);

            Integer receivedData = exchanger.exchange(dataToSend);
            System.out.println("First Thread is received " + receivedData);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("First Thread is interrupted");
        }
    }
}
class SecondThread implements Runnable {
    private final Exchanger<Integer> exchanger;
    public SecondThread(Exchanger<Integer> exchanger) {
        this.exchanger = exchanger;
    }
    @Override
    public void run() {
        int dataToSend = 20;
        try {

            Thread.sleep(1000);
            System.out.println("Second Thread is Sending data...."+ dataToSend);

            Integer receivedData = exchanger.exchange(dataToSend);
            System.out.println("Second Thread is received " + receivedData);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Second Thread is interrupted");
        }
    }
}