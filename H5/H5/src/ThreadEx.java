public class ThreadEx extends Thread{
    @Override 
    public void run(){
        int a = 10;
        int b = 12;
        int resault = a + b;
        System.out.println("resault : " + resault);
    }
}
