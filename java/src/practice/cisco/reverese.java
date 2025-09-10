package practice.cisco;

import java.util.Scanner;

public class reverese {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a name:");
		String name=sc.next();
		
		StringBuffer rev;
		
		/*StringBuffer s=new StringBuffer(String.valueOf(num));
		rev=s.reverse();
		
		System.out.println(rev);*/
		
		StringBuffer s=new StringBuffer(name);
		System.out.println(s.reverse());
	}

}
