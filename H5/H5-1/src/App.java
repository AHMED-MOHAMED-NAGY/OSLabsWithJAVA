public class App {
    public static void main(String[] args) throws Exception {
        new NewThread("Thread 1");
        new NewThread("Thread 2");
        new NewThread("Thread 3");
        try {
            Thread.sleep(8000);
        } catch (Exception e) {
            // TODO: handle exception
            // print err
        }
    }
}
