package lock;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLockDemo {
    public static void main(String[] args) {
        SharedResource sr = new SharedResource();
        for (int i = 0; i < 3; i++) {
            Thread readerThread = new Thread(()->{
                for(int j=0;j<5;j++){
                    sr.getSharedValue();
                }
            });
            readerThread.setName("ReaderThread"+i);
            readerThread.start();
        }

        Thread writerThread = new Thread(()->{
            for(int j=0;j<10;j++){
                sr.increment();

            }
        });
        writerThread.setName("WriterThread");
        writerThread.start();
    }
}
class SharedResource{
    private int counter = 0;
    private final ReadWriteLock lock = new ReentrantReadWriteLock();
    public void increment(){
        lock.writeLock().lock();
        try {
            counter++;
            System.out.println(Thread.currentThread().getName()+": increment -> " + counter);
            Thread.sleep(100); // Slow down writer
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.writeLock().unlock();
        }
    }

    public void getSharedValue(){
        lock.readLock().lock();
        try {
            System.out.println(Thread.currentThread().getName()+": getSharedValue -> " + counter);
            Thread.sleep(50); // Slow down reader
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.readLock().unlock();
        }
    }

}