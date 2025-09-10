package cisco.inter;

import java.util.Scanner;

public class mtest {

	public static void main(String[] args) {
	    
	    
		notmore n=new notmore();
		Scanner s=new Scanner(System.in);
		
		System.out.println("to perfoam all data press save ---1");
		System.out.println("to get the id press ----2");
		System.out.println("to get the name press ----3");
		System.out.println("to get the all data ----4");
		
		int choice=s.nextInt();
		
		switch(choice) {
		case 1: System.out.println("to print sid");
				int sid=s.nextInt();
				
				
				boolean y=n.sid(sid);
				if(y==false) {
					System.out.println("to print sname");
					String sname=s.next();
					System.out.println("to print smarks");
					double smarks=s.nextDouble();
					System.out.println("to print sage");
					int sage=s.nextInt();
					System.out.println("to print squal");
					String squal=s.next();
					n.getdata(new more(sid, sname, smarks, sage, squal));
				}else {
					System.out.println("adjust");
				}
				break;
				
		case 2: System.out.println("to print the sid");
				n.getbyid(s.nextInt());
			break;
		case 3: System.out.println("to print the name");
		        n.getbyname(s.next());
			break;
		case 4:System.out.println("to get alldata");
				n.getall();
			break;
		default:System.out.println("please chosse the correct operation");
			break;
		}
		
		

	}

}
