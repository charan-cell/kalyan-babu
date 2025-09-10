package villu;

import java.io.File;
import java.nio.file.DirectoryStream.Filter;

public class program {

	public static void main(String[] args) {
		
		String s="D:\\New folder\\charan.txt";
		File F =new File(s);
		System.out.println(F.length()); 
		
		System.out.println(F.exists());
		System.out.println(F.getAbsolutePath());
		System.out.println(F.getFreeSpace());
		System.out.println(F.getName());
		System.out.println(F.getParent());
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		/*System.out.println("program started");
		int fnum=9;
		int snum=0;
		int result = 0;
		try {
		result=fnum/snum;
		}
		catch(ArithmeticException ae) {
			System.out.println(ae.toString());
			System.out.println("out put:"+result);
			
		}
		
		finally {
			System.out.println("finally block");
			
		}
		
		
		System.out.println("program ended");*/
	}
	
}
