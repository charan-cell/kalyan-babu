package finalize;

public class test {

	public static void main(String[] args) {
		
		emp e1=new emp();
		emp e2=new emp();
		System.out.println(e1.hashCode());
		System.out.println(e2.hashCode());
		e1=e2;
		System.gc();
		System.out.println(e1.hashCode());
		System.out.println(e2.hashCode());

		
	}

}

