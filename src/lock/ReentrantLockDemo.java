package lock;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockDemo {
    private final ReentrantLock lock = new ReentrantLock();
    private int sharedData = 0;

    public void methodA(){
        lock.lock();
        try{
            sharedData++;
            System.out.println("methodA, shared data : " + sharedData);
            methodB();
        }finally {
            lock.unlock();
        }
    }

    public void methodB(){
        lock.lock();
        try{
            sharedData--;
            System.out.println("methodB, shared data : " + sharedData);
        }finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        ReentrantLockDemo reentrantLockDemo = new ReentrantLockDemo();
        for (int i = 0; i < 10; i++) {
            new Thread(reentrantLockDemo::methodA).start();
        }
    }
}
