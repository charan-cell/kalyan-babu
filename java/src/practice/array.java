package practice;

public class array {
	public static void main(String[] args) {
		//int arr[]= {12,35,56,58,98,66,43,87,80,65};
		int num=7;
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
		}
		
		
		
		
		
		
		
		
		
		/*int arr[]= {12,35,56,58,98,66,43,87,80,65};
		for(int i=0;i<=9;i++) {
			if(arr[i]>50 & arr[i]<70) {
				System.out.println(arr[i]);
			}
		}*/
		
	}
	public static void main4(String[] args) {
		int arr[]= {12,35,56,58,98,66,43,87,80,65};
		int total=0;
		for(int i=0;i<=9;i++) {
			total=total+arr[i];
		}
		System.out.println(total);
	}
	
	
	
	
	
	
	
	
	
	public static void main2(String[] args) {
		int arr[]= {12,35,56,78,98,65,43,87,80,65};
		int count=0;
		for(int i=0;i<=9;i++) {
			if(arr[i]%2==0) {
				count++;
				//System.out.println("even");
			}
		
				//System.out.println("odd");
			
		}
		System.out.println(count);
	}
	
	
	
	
	
	
	

	public static void main1(String[] args) {
		int arr[]= {12,34,56,78,98,65,43,87,87,65};
		int count=0;
		for(int i=0;i<=9;i++) {
			count++;
		}
		System.out.println(count);

	}

}
