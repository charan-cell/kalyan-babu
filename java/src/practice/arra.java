package practice;

public class arra {

	public static void main(String[] args) {
		int[] array= {12,56,98,76,54};
		int largest=array[0];
		
		for(int i=0;i<array.length;i++) {
			if(array[i]>largest) {
				
				largest=array[i];
			}
		}
		System.out.println(largest);

	}

}
