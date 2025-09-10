package practice.cisco;

public class one {

	public static void main(String[] args) {
		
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
		
		String str="madam";
		String rev="";
		
		 int len=str.length();
		
		for(int i=len-1;i>=0;i--) {
			rev=rev+str.charAt(i);
			
		}
		System.out.println(rev);
		
		if(str.equals(rev)) {
			System.out.println("palindrome number");
		}else {
			System.out.println("not palindrome");
		}
		
		
		
		
		
		
		
		
		
		
		

	}

}
