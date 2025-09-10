package villu;

import java.io.BufferedReader;

import java.io.FileNotFoundException;
import java.io.FileReader;

import java.io.IOException;

public class give {

	public static void main(String[] args) {
		
		try {
			String path ="D:\\ram";
			FileReader F=new FileReader(path);
			BufferedReader h=new BufferedReader(F);
			System.out.println(h.readLine());
		}catch(FileNotFoundException a) {
			System.out.println(a);
		}catch(IOException n) {
			System.out.println(n);
		}
		
		
		
		
		
		
		
		
		
		/*String path ="D:\\cherry";
		File y=new File(path);
		System.out.println(y.canRead());
		System.out.println(y.getAbsolutePath());
		System.out.println(y.getParent());
		System.out.println(y.getTotalSpace());*/
	}

}
