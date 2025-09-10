package slokam;

public class practice {
	int a=13;
	int b=10;
	
	void add(int a,int b) {
		System.out.println("start of add method"+a);
		System.out.println(a+b);
		System.out.println("end of add method"+b);
	}
	
	void sub() {
		System.out.println("start of sub method"+a);
		System.out.println(a-b);
		System.out.println("end of sub method"+b);
	}
	void mul() {
		System.out.println("start of mul method "+a);
		System.out.println(a*b);
		System.out.println("end of mul method "+b);
	}
	void mod(int a,int b) {
		System.out.println("start of mod method "+a);
		System.out.println(a%b);
		System.out.println("end of mod method "+b);
	}
	void div(int a,int b) {
		System.out.println("start of div method "+a);
		System.out.println(a/b);
		System.out.println("end of div method "+b);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		practice  p=new practice ();
		p.add(12,13);
		p.sub();
		p.mul();
		p.mod(44, 32);
		p.div(108,12);
		System.out.println("hello");
		
		}
}
	
	


