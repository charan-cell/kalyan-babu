package cisco.inter;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class notmore {
	
	public void getdata(more std) {
		
		System.out.println("to save the data"+std);
		String path="D:\\New folder\\mr.txt";
		try {
		FileWriter fr=new FileWriter(path,true);
		BufferedWriter br=new BufferedWriter(fr);
		
		String s=std.getSid()+","+std.getSname()+","+std.getSage()+","+std.getSmarks()+","+std.getSqual();
		System.out.println(s);
		
		br.write(s);
		br.newLine();
		br.flush();
		
		}catch(Exception e) {
			
		}
		
		
	}
	public void getbyid(int sid) {
		System.out.println("to get the id"+sid);
		
		String path="D:\\New folder\\mr.txt";
		try {
		FileReader fr=new FileReader(path);
		BufferedReader br=new BufferedReader(fr);
		more std=new more();
		for(String str=br.readLine();str!=null;str=br.readLine()) {
			
			String [] data=str.split(",");
		
			if(sid==Integer.valueOf(data[0].trim())) {
				std.setSid(Integer.valueOf(data[0]));
				std.setSname(data[1]);
				std.setSage(Integer.valueOf(data[2]));
				std.setSmarks(Double.parseDouble(data[3]));
				std.setSqual(data[4]);
				
				System.out.println(std.getSid());
				System.out.println(std.getSname());
				System.out.println(std.getSage());
				System.out.println(std.getSmarks());
				System.out.println(std.getSqual());
			}
		
		}
		}catch(Exception e) {
			System.out.println(e);
		}
	}
	public boolean sid(int sid) {
		boolean flag=false;
	
		try {
			FileReader fr=new FileReader("D:\\New folder\\mr.txt");
			BufferedReader br=new BufferedReader(fr);
			more std=new more();
			for(String str=br.readLine();str!=null;str=br.readLine()) {
				
				String [] data=str.split(",");
			
				if(sid==Integer.valueOf(data[0])) {
					flag=true;
				}
				break;
			}
		}catch(Exception e) {
			System.out.println(e);
		}
				
		return flag;
	}
	
	public void getbyname(String sname) {
		System.out.println("to get the name"+sname);
	}
	public void getall() {
		System.out.println("to get all the data");
	}
	

}
