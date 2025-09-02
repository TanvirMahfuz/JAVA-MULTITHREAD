package executor;

public class Task implements Runnable{
    private final int taskId;
    public Task(int taskId){
        this.taskId=taskId;
    }

    @Override
    public void run() {
        StringBuilder sb = new StringBuilder();
        sb.append("Task with Id: ");
        sb.append(taskId);
        sb.append(" being executed by thread ");
        sb.append(Thread.currentThread().getName());
        System.out.println(sb.toString());

        try{
            Thread.sleep(500);
        }catch (InterruptedException e){
            System.out.println("Interrupted");
        }

    }
}