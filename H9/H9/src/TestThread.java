public class TestThread {
    public static void main(String [] args) throws InterruptedException
    {
        Ortalama x1 = new Ortalama(args);
        Min x2 =new Min(args);
        Max x3 = new Max(args);

        x1.start();
        x2.start();
        x3.start();
        // if we use run threads doesn't created and all of tasks main thread will do it
    }
}
/// javac to compaling --> to run .java files
/// java to run .class files 
/// java -jar *.jar --> to run JAR files 

class Ortalama extends Thread {
    String []a;
    double ortalama;
    double toplama;

    public Ortalama (String [] k){
        a = k;
    }
    @Override 
    public void run(){
        for (int i = 0; i < a.length; i++){
            toplama += Double.parseDouble(a[i]);
        }
        ortalama = toplama/a.length;
        System.out.println("Ortalama = "+ ortalama);
    }
}


class Min extends Thread {
    String []a;
    double min;

    public Min(String [] k){
        this.a = k;
    }

    @Override
    public void run (){
        min = Double.parseDouble(a[0]);
        for (int i = 1; i < a.length; i++){
            if (Double.parseDouble(a[i])< min)
            {
                min = Double.parseDouble(a[i]);
            }
        }
        System.out.println("min = "+ min);
    }
}


class Max extends Thread {
    String []a;
    double max;

    public Max(String [] k){
        this.a = k;
    }

    @Override
    public void run (){
        max = Double.parseDouble(a[0]);
        for (int i = 1; i < a.length; i++){
            if (Double.parseDouble(a[i]) > max)
            {
                max = Double.parseDouble(a[i]);
            }
        }
        System.out.println("max = "+ max);
    }
}