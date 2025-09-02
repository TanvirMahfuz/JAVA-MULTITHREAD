package threading;

public class ExtendsThreadClass {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new ThreadOne();
        Thread t2 = new ThreadTwo();
        t2.join();
        t1.start();

        t2.start();

    }
}

class ThreadOne extends Thread{
    @Override
    public void run() {
        for (int i = 0; i <10; i++){
            System.out.println("Thread one");

        }
    }
}

class ThreadTwo extends Thread{
    @Override
    public void run() {
        for (int i = 0; i <10; i++){
            System.out.println("Thread two");

        }
    }
}