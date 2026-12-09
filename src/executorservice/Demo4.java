package executorservice;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Demo4 {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ExecutorService executorService= Executors.newFixedThreadPool(3);

        Future<?> future1=executorService.submit(()->{
            try{
                Thread.sleep(2000);
            } catch(InterruptedException e){
                throw new RuntimeException(e);
            }
            System.out.println("Email sent");
        });

        Future<?> future2=executorService.submit(()->{
            try{
                Thread.sleep(2000);
            } catch(InterruptedException e){
                throw new RuntimeException(e);
            }
            System.out.println("Sms sent");
        });

        Future<?> future3=executorService.submit(()->{
            try{
                Thread.sleep(2000);
            } catch(InterruptedException e){
                throw new RuntimeException(e);
            }
            System.out.println("Whatsapp message sent");
        });

        future1.get();
        future2.get();
        future3.get();

        System.out.println("All notifications sent successfully");

        executorService.shutdown();
    }
}
