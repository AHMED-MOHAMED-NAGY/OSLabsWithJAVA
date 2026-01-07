import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.File;

public class App {
 public static void main (String [] args)
 {
	 if (args.length !=3)
	 {
		 
		 System.out.println("No command");
		 System.exit (0);
		 
	 }
	 try {
		 
		 ProcessBuilder builder = 
				 new ProcessBuilder (args[0] , args[1] , args[2] , "www.sakarya.edu.tr");
		 
		 Process subprocess = builder.start();
		 //--------------------------------
		 long me  = ProcessHandle.current().pid();
		 System.out.println("parent (java) pid  = "+me );
		 Long childProcessID = subprocess.pid();
		 
		 long ParentID = ProcessHandle 
				 .of(childProcessID)
				 .flatMap(ProcessHandle::parent)
				 .map(ProcessHandle::pid)
				 .orElse(-1L);
		 System.out.println("child PID = "  + childProcessID + "parent = +" + ParentID);
		 
		// -------------------------------
		 InputStream is = subprocess.getInputStream();
		 InputStreamReader isr =  new InputStreamReader (is);
		 
		 BufferedReader br = 
				 new BufferedReader (isr);
		 String line = null;
		 while((line = br.readLine()) != null)
{
	
	System.out.println(line);
	
	
}
		 br.close();
	 } catch (Exception e) {
		e.printStackTrace();
	}
}
}