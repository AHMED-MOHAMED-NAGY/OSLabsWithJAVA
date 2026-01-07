public class uretici extends Thread{
    private KubDelik kDelik;
    private int number;

    public uretici(KubDelik c, int number){
        kDelik = c;
        this.number = number;
    }
    @Override 
    public void run(){
        for (int i = 0;i <10 ;i++)
        {
            kDelik.put(i);
            System.out.println("uretici # "+this.number+" put: "+ i);
            try {
                sleep((int) (Math.random()*100));
            } catch (InterruptedException e) {
                // TODO: handle exception
            }
        }
    }
}
