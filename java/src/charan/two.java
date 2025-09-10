package charan;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class two {
	
	
	public void getdata(one std) {
		String path="D:\\New folder\\hello.txt";
		FileWriter fr=null;
		BufferedWriter br=null;
		
		try {
			
			fr=new FileWriter(path,true);
			br=new BufferedWriter(fr);
		
			String sd=std.getSid()+","+std.getSname()+","+std.getSmarks()+","+std.getSage()+","+std.getSqual();
			br.write(sd);
			br.newLine();
			br.flush();
			
		} catch (Exception e) {
			
		}
	}

}
