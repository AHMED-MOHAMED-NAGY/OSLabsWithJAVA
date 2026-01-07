public class App {
    public static void main(String[] args){
        ThreadB b = new ThreadB();
        b.start();

        synchronized(b){
            /// sadece bir thread calisir
            try {
                    System.out.println("b threadini isini bitmesini bekle...");
                    b.wait();
            } catch (Exception e) {
                // TODO: handle exception
                e.printStackTrace();
            }
        }


        System.out.println("Toplam " + b.total); /// bu ana thread ve daha once calisiyor
    }
    
}