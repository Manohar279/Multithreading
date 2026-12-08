package synchronizekeyword;


public class Demo {
    public static void main(String[] args) throws InterruptedException{
        Counter counter=new Counter();


        Thread t1=new Thread(()->{
            for(int i=0;i<100;i++){
                counter.increment();
            }
        });

        Thread t2=new Thread(()->{
            for(int i=0;i<100;i++){
                counter.increment();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Result : " + counter.count);

    }
}
