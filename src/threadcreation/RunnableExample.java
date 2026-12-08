package threadcreation;


class MyTask implements Runnable{

    @Override
    public void run(){

        for(int i=1;i<=5;i++){
            System.out.println(Thread.currentThread().getName() + " :" + i);
        }
    }

}
public class RunnableExample {

    public static void main(String[] args){
        MyTask task1=new MyTask();
        MyTask task2=new MyTask();

        Thread t1=new Thread(task1);
        Thread t2=new Thread(task2);

        t1.setName("Runnable-Thread-1");
        t2.setName("Runnable-Thread-2");

        t1.start();
        t2.start();
    }
}
