public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        ThreadEx t1 = new ThreadEx();
        t1.start(); // start creat new thread 
        // t1.run(); // run make all of thing from main thread
    }
}
