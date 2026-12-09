package executorservice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Demo1 {
    public static void main(String[] args){
        ExecutorService executorService= Executors.newFixedThreadPool(3);

        executorService.execute(()->{
            System.out.println("Task1 executing "+ Thread.currentThread().getName());
        });

        executorService.execute(()->{
            System.out.println("Task2 executing "+ Thread.currentThread().getName());
        });

        executorService.execute(()->{
            System.out.println("Task3 executing "+ Thread.currentThread().getName());
        });


        System.out.println("Main method continues "+ Thread.currentThread().getName());

    }

}
