import java.util.concurrent.locks.Lock;

public class TestThread{
    public static Object Lock1 = new Object();
    public static Object Lock2 = new Object();

    public void main(String[] args){
        ThreadDemo1 t1 = new ThreadDemo1();
        ThreadDemo2 t2 = new ThreadDemo2();

        t1.start();
        t2.start();
    }
    private static class ThreadDemo1 extends Thread{
        @Override 
        public void run (){
            synchronized (Lock1){
                System.out.println("Thread 1: Hilding lock 1...");
                try {
                    Thread.sleep(10);
                } catch (Exception e) {
                    // TODO: handle exception
                }
                System.out.println("Thread 1: Waiting lock 2...");
                synchronized(Lock2){
                    System.out.println("Thread 1: Hilding lock 1 & 2...");
                }
            }
        }
    }
    private static class ThreadDemo2 extends Thread{
        @Override 
        public void run (){
            synchronized (Lock2){
                System.out.println("Thread 2: Hilding lock 2...");
                try {
                    Thread.sleep(10);
                } catch (Exception e) {
                    // TODO: handle exception
                }
                System.out.println("Thread 2: Waiting lock 1...");
                synchronized(Lock2){
                    System.out.println("Thread 2: Hilding lock 1 & 2...");
                }
            }
        }
    }
}