package villu;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.Filereader;
import java.io.Reader;


public class hell {
	
	
	
	
	public static void main(String[] args) {
		String path= "D:\\New folder\\cherry.txt";
		FileReader fr=null;
		BufferedReader br=null;
		
		
		try {
			fr=new FileReader(path);
			br=new BufferedReader(fr);
			
			for(String s=br.readLine();s!=null;s=br.readLine()) {
				//System.out.println(s);
				
				String[] data=s.split(",");
				student st=new student();
				int sid=Integer.valueOf(data[0]);
				String sname=data[1];
				int sage=Integer.valueOf(data[3]);
				double smarks=Double.valueOf(data[4]);
				String sqal=data[5];
				
				
				
				
				
				System.out.println("------------------");
				
			}
			
		
			
		}catch(Exception w){
	}

}

}	
