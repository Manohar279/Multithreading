package threadlifecycle;

public class TimedWaiting {
    public static void main(String[] args) throws InterruptedException{
        Thread t1=new Thread(()->{
            try{
                Thread.sleep(5000);
            }catch(InterruptedException e){
                throw new RuntimeException(e);
            }
        });

        t1.start();

        Thread.sleep(1000);

        System.out.println(t1.getState());
    }
}
