package callable;

import java.util.concurrent.*;

public class CallableDemo {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        try (ExecutorService executorService = Executors.newFixedThreadPool(2)) {
            Future<Integer> result= executorService.submit(new ReturnValueTsk());
            System.out.println(result.get());
            System.out.println("Its like javascipt promise       ");
        }
    }
}

class ReturnValueTsk implements Callable<Integer> {
    @Override
    public Integer call() throws Exception {
        return 12;
    }
}
