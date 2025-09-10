package charan;

import java.util.Scanner;

public class three {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the id");
		int sid=sc.nextInt();
		System.out.println("enter the name");
		String sname=sc.next();
		System.out.println("enter the marks");
		double smarks=sc.nextDouble();
		System.out.println("enter the age");
		int sage=sc.nextInt();
		System.out.println("enter the qual");
		String squal=sc.next();
		
		one r=new one();
		r.setSid(sid);
		r.setSname(sname);
		r.setSmarks(smarks);
		r.setSage(sage);
		r.setSqual(squal);
		
		
		two n=new two();
		n.getdata(r);
		
		
		
		

	}

	

	

}
