package threading;

public class DaemonThreadDemo {
    public static void main(String[] args) {
        Thread daemonThread = new Thread(new DaemonHelper());
        Thread userThread = new Thread(new UserHelper());
        daemonThread.setDaemon(true);
        daemonThread.start();
        userThread.start();
    }
}

class DaemonHelper  implements Runnable {
    @Override
    public void run() {
        int count = 0;
        while (count < 500){
            try{
                Thread.sleep(100);
            }catch (InterruptedException e){
                System.out.println(e.getMessage());
            }
            count++;
            System.out.println("daemon thread running.");
        }
    }
}

class UserHelper implements Runnable {
    @Override
    public void run() {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("\tuser thread stopped.");
    }
}