package threadlifecycle;

public class Waiting {
    public static void main(String[] args) throws InterruptedException{
        Thread t1=new Thread(()->{
            try{
                Thread.sleep(5000);
            }catch(InterruptedException e){
                throw new RuntimeException(e);
            }
        });

        t1.start();

        System.out.println("Main is about to wait");

        t1.join();

        System.out.println("Main continues");

    }
}
