package concurrent_collection;

import java.util.concurrent.CountDownLatch;

public class Restaurant {
    public static void main(String[] args) throws InterruptedException {
        int numberOfChef = 3;
        CountDownLatch latch = new CountDownLatch(numberOfChef);

        new Thread(new Chef("Chef A", "Pizza",latch)).start();
        new Thread(new Chef("Chef B", "Pasta",latch)).start();
        new Thread(new Chef("Chef C", "Fries",latch)).start();
        latch.await(); //continues the program until the countdown is zero

        System.out.println("All Dishes are ready");
    }
}
class Chef implements Runnable {
    private final String name;
    private final String dish;
    private final CountDownLatch latch;
    public   Chef(String name, String dish, CountDownLatch latch) {
        this.name = name;
        this.dish = dish;
        this.latch = latch;
    }
    @Override
    public void run() {
        try{
            System.out.println("Chef " + name + " is preparing "+ dish);
            Thread.sleep(2000);
            System.out.println("Chef " + name + " has prepared "+ dish);
            latch.countDown();

        }catch (InterruptedException e){
            System.out.println(e.getMessage());
        }


    }
}
