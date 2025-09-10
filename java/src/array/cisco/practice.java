package array.cisco;

public class practice {
	
	public static void main(String[] args) {
		int arr[]= {56,87,98,97,67,43,67,54,76,65};
		int primecount=0;
	int count=0;
	for(int j=0;j<=9;j++) {
		
	for(int i=0;i<=arr[j];i++) {
		if(j%2==0) {
			count++;
		}
	}
	}
		if(count==2) {
			 primecount++;
		}
		System.out.println(primecount);
	}
}
