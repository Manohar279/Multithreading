package executorservice;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Demo5 {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ExecutorService executorService= Executors.newFixedThreadPool(3);

        Future<Integer> future1=executorService.submit(()->{

            System.out.println("Account balance");
            return 30000;
        });

        Future<Integer> future2=executorService.submit(()->{

            System.out.println("Mutual funds balance");
            return 50000;
        });

        Future<Integer> future3=executorService.submit(()->{
            System.out.println("FD balance");
            return 40000;
        });

        Integer balance1=future1.get();
        Integer balance2=future2.get();
        Integer balance3=future3.get();

        System.out.println(balance1+balance2+balance3);
    }
}
