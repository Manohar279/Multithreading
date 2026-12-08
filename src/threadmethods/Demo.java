package threadmethods;

public class Demo {
    public static void main(String[] args) throws InterruptedException{
        Thread t1=new Thread(()->{
            for(int i=1;i<=19;i=i+2){
                System.out.println(i);
                try{
                   Thread.sleep(3000);
                }catch (InterruptedException e){

                }
            }
        });

        Thread t2=new Thread(()-> {
            for (int i = 2; i <= 20; i = i + 2) {
                System.out.println(i);
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {

                }
            }
        });
        t1.start();
        Thread.sleep(2000);
        t2.start();



    }
}
