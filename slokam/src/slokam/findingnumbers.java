package slokam;

public class findingnumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks=109;
		if(marks<35 && marks<=35) {
			System.out.println("fail");
		}
		if(marks>=36 && marks <=50) {
			System.out.println("pass");
		}
		if(marks>=51 && marks<=89) {
			System.out.println("second class");
		}
		if(marks>=90 && marks<=100) {
			System.out.println("first class");
		}
		if(marks<0 || marks>100) {
			System.out.println("invalid");
		}
	}

}
