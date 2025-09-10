package practice.cisco;

public class sumofarray {

	public static void main(String[] args) {
		
		int a[] = {2,4,6,8,3};
		
		int sum=0;
		
		for(int i=0;i<=a.length-1;i++) {
			
			sum=sum+a[i];
			
		}System.out.println(sum);
	}

}
