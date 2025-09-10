package practice.cisco;

import java.util.Scanner;

public class prac {

	public static void main(String[] args) {
		
		//palindrome  
		
		
		/*Scanner sc=new Scanner(System.in);
		System.out.println("enter the number:");
		int num=sc.nextInt();
		
		int rev=0;
		
		/*while(num!=0) {
			
			rev=rev*10+num%10;
			num=num/10;
		}
			System.out.println(rev);
		
		StringBuffer s=new StringBuffer(String.valueOf(num));
		StringBuffer k=s.reverse();
		
		System.out.println(k);*/
			
		//prime or not prime
		
		/*int num=7;
		int count=0;
		
		for(int i=1;i<=num;i++) {
			if(num%i==0) {
				count++;
			}
		}
		if(count==2) {
			System.out.println("prime");
		}else {
			System.out.println("not prime");
		}*/
		
		//reverse of String
		
		String name="cherry";
		String rev="";
		
		int len=name.length();
		for(int i=len-1;i>=0;i--) {
			rev=rev+name.charAt(i);
		}
		
		System.out.println(rev);	
	
	}
}
