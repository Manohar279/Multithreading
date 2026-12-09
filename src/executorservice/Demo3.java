package executorservice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Demo3 {
    public static void main(String[] args){
        ExecutorService executorService= Executors.newFixedThreadPool(3);

        executorService.execute(()->{
            try{
                Thread.sleep(2000);
            } catch(InterruptedException e){
                throw new RuntimeException(e);
            }
            System.out.println("Email sent");
        });

        executorService.execute(()->{
            try{
                Thread.sleep(2000);
            } catch(InterruptedException e){
                throw new RuntimeException(e);
            }
            System.out.println("Sms sent");
        });

        executorService.execute(()->{
            try{
                Thread.sleep(2000);
            } catch(InterruptedException e){
                throw new RuntimeException(e);
            }
            System.out.println("Whatsapp message sent");
        });

        System.out.println("All notifications sent successfully");
    }
}
