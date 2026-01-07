import java.util.concurrent.Semaphore;

public class Example extends Thread{
    int id;
    static Semaphore semaphore = new Semaphore(1); // ayni anda bir thread buraya girebilir
    public Example (int id){
        this.id = id;
    }
    @Override 
    public void run (){
        try{
            semaphore.acquire();
        }catch (InterruptedException e){
        }
        System.out.println("Kiritik bolge: "+getName());
        semaphore.release();
        System.out.println("Thread birakildi: "+getName());

    }

    public static void main(String [] args){
        Example esim1 = new Example(5);
        Example esim2 = new Example(2);
        esim1.start();
        esim2.start();
    }
}
