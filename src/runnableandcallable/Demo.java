package runnableandcallable;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Demo {
    public static void main(String[] args) throws Exception{
        ExecutorService executorService= Executors.newFixedThreadPool(2);

        executorService.submit(()->{
            System.out.println("Task is executing "+ Thread.currentThread().getName());

        });

        Future<Integer> future=executorService.submit(()->{
            System.out.println("Fetching value " + Thread.currentThread().getName());
            return 100;
        });

        Integer result = future.get();

        System.out.println("Returned value: " + result);

        executorService.shutdown();

    }

}
