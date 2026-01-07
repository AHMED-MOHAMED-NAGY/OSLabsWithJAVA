public class App {
    public static void main(String[] args) throws Exception {
        KubDelik c = new KubDelik();
        uretici p1 = new uretici(c, 1);
        tuketici c1 = new tuketici(c, 1);

        p1.start();
        c1.start();
    }
}
