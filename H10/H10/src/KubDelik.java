public class KubDelik {
    private int contents;
    private boolean available = false; // icinde eleman yok

    public synchronized int get(){
        while (available == false){
            try {
                wait();
            }catch(InterruptedException e){

            }
        }
        available = false;
        notifyAll();
        return contents;
    }

    public synchronized void put(int value){
        while (available == true) { // buffer dolu
            try {
                wait();
            } catch (InterruptedException e) {
                // TODO: handle exception
            }
        }
        contents = value;
        available = true;
        notifyAll();
    }
}
