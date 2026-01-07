class NewThread implements Runnable
{
    String Name;
    Thread thread;

    NewThread(String Name){
        this.Name = Name;

        thread = new Thread(this,Name);
        System.out.println(" new thread : "+thread+" created");
        thread.start();
    }
    public void  run(){
        try {
            for (int j =5;j>0;j--){
                System.out.print(Name + " ");
                System.out.println(j);
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}