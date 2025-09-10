package array.cisco;

public class array {

	public static void main(String[] args) {
		int arr[]= {32,73,53,93,97,42,94,87,65,90};
		
		
		for(int i=0;i<=9;i++) {
			if(i%2==0 || arr[i]%2==0) {
				System.out.println(i+":"+arr[i]);
			}
		}
		
		

	}

}
