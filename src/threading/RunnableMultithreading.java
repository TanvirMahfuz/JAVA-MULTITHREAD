package threading;

public class RunnableMultithreading {
    public static void main(String[] args) {
        Thread t1 = new Thread(new Thread1());
        Thread t2 = new Thread(new Thread2());
        t1.start();
        t2.start();

    }
}
class Thread1 implements Runnable {
    @Override
    public void run() {
        for ( int i = 0; i < 10; i++ ) {
            System.out.println("Thread1");
        }
    }
}
class Thread2 implements Runnable {
    @Override
    public void run() {
        for ( int i = 0; i < 10; i++ ) {
            System.out.println("\tThread2");
        }
    }
}