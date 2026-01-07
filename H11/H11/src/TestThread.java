public class TestThread {
    public final static int NUMTHREADS =3;
    public static int sharedData = 0;
    public static int sharedData2 = 0;


    static class theLock extends Object {
        
    }

    static public theLock lockObject1 = new theLock();

    static class theThread extends Thread {
        @Override
        public void run()
        {
            System.out.println("Thread " + getName() + ": Girdi");
            synchronized(lockObject1){
                System.out.println("Thread "+ getName() + " Kiritik bolge basla, senkron blok tutldu");
                ++sharedData;
                --sharedData2;
                System.out.println("Thread "+getName()+ " kiritik bolge bitir, senkron blogu birak");
            }
        }
    }

    public static void main(String [] args) throws InterruptedException{
        theThread threads [] = new theThread[NUMTHREADS];
        System.out.println("Test islemine gir");
        System.out.println("Paylasimli veriye erisimi engelemek icin senkronize et");
        synchronized(lockObject1){
            System.out.println("Thread olustur");
            for (int i =0; i < NUMTHREADS; ++i){
                threads[i] = new theThread();
                threads[i].start();
            }
            System.out.println("Paylasilan veri isi icin bekle");
            try {
                Thread.sleep(3000);
                
            } catch (Exception e) {
                // TODO: handle exception
                System.out.println("bekleme bitti");
            }
            System.out.println("Kilitli veriyi ac");
        }


        System.out.println("Threadleri isinin bitmesi icin bekle");
        for (int i = 0;i < NUMTHREADS; ++i){
            threads[i].join();
        }
        System.out.println("Shared Data: " + sharedData);
        System.out.println("Shared Data 2: " + sharedData2);
    }
}
