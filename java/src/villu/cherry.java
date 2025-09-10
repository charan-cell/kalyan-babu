package villu;

public class cherry {

	public static void main(String[] args) {
		
		System.out.println("start");
		
		String [] w= {"cher","poo"};
		
		try {
		 System.out.println(10/2);
		 System.out.println(w[3]);
		}
		catch(ArithmeticException ae){
			System.out.println("output :"+ae);
			
		}
			
		catch(ArrayIndexOutOfBoundsException we) {
			System.out.println("output :"+we);
			throw we;
			
		}
			
			
		
		System.out.println("end");
			
		
		
	}

}
