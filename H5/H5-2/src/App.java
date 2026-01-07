public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        PrintChar p1 = new PrintChar('a', 100);
        PrintChar p2 = new PrintChar('a', 100);
        // PrintNum p3 = new PrintChar(100);

        p1.start();
        p2.start();
        // p3.start();
    }
}
