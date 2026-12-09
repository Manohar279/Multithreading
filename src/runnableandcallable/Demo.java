package runnableandcallable;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Demo {
    public static void main(String[] args){
        ExecutorService executorService= Executors.newFixedThreadPool(2);

        executorService.submit(()->{
            System.out.println("Task is executing "+ Thread.currentThread().getName());
        });

        executorService.submit(()->{
            System.out.println("Fetching value " + Thread.currentThread().getName());
            return 100;
        });

    }

}
