public class tuketici extends Thread{
    private KubDelik kDelik;
    private int number; // thread no 

    public tuketici (KubDelik c, int number){
        kDelik = c;
        this.number = number;
    }

    @Override
    public void run(){
        int value =0;
        for (int i =0; i< 10; i++){
            value = kDelik.get();
            System.out.println("Tuketici # "+ this.number+" got: "+ value);
        }
    }
}
