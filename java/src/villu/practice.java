package villu;

public class practice {
	
	public void m1() {
		System.out.println("m1 started");
		m2();
		System.out.println("m1 ended");
	}
	
	public void m2() {
		System.out.println("m2 started");
		m3();
		System.out.println("m2 ended");
	}
	
	public void m3() {
		System.out.println("m3 started");
		System.out.println("m3 ended");
	}

	public static void main(String[] args) {
		
		System.out.println("main method started");
		practice b=new practice();
		b.m1();
		System.out.println("main method ended");
		
		
		

	}

}
