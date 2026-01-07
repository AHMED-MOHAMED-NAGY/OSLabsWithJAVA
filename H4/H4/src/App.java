
// public class App {
//     public static void main(String[] args) throws Exception {
//         try {
//             System.out.println("MS paint is opened");
//                 Runtime rt =Runtime.getRuntime();
//                 Process p = rt.exec("mspaint.exe");
//                 p.waitFor();
//                 System.out.println("MS paint is closed");
                
//         } catch (Exception e) {
//             System.out.println("ERR "+ e);
//         }
//     }
// }

///////////////////////////////////////////////
/// 
// public class App {
//     public static void main(String[] args) throws Exception {
//         try {
//             System.out.println("MS paint is opened");
//                 Runtime rt =Runtime.getRuntime();
//                 Process p = rt.exec("mspaint.exe");
//                 p.waitFor();
//                 System.out.println("MS paint is closed");

                
//                 System.out.println("winver is opened");
//                 Process p2 = Runtime.getRuntime().exec("winver.exe");
//                 p2.waitFor();
//                 System.out.println("winver is closed");
                
//         } catch (Exception e) {
//             System.out.println("ERR "+ e);
//         }
//     }
// }


public class App {
    public static void main(String[] args) throws Exception {
        try {
            System.out.println("MS paint is opened");
                Runtime rt =Runtime.getRuntime();
                Process p = rt.exec("C:\\Program Files\\Notepad++\\notepad++.exe");
                
                
                System.out.println("winver is opened");
                Process p2 = Runtime.getRuntime().exec("calc.exe");

                
                p.waitFor();
                System.out.println("MS paint is closed");

                p2.waitFor();
                System.out.println("winver is closed");
                
        } catch (Exception e) {
            System.out.println("ERR "+ e);
        }
    }
}
