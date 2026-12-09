package executorservice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Demo2 {
    public static void main(String[] args){
        ExecutorService executorService= Executors.newFixedThreadPool(3);

        for(int i=1;i<=100;i++){
            executorService.execute(()->{
                System.out.println("Tasks executing "+Thread.currentThread().getName());
            });
        }
    }
}
