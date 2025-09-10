package villu;

public class helloo {

	public static void main(String[] args) {
		
		System.out.println("start");
		
		try {
			System.out.println("try 1");
			System.out.println("output :"+10/2);
			
			try {
				System.out.println("nested try");
				System.out.println(20/2);
				
			}catch(ArithmeticException a) {
				System.out.println("output :"+a);
				
			}
			
		}catch(ArithmeticException b) {
			System.out.println("output :"+b);
			
			
			
			
		}
		System.out.println("end");

	}

}
