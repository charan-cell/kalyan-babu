package cisco.inter;

public interface cibil {
	
	double u=20;
	
	public abstract double roi(double roi);
	
	public abstract double loan(double ammount);
	
	 static void staticmethod() {
		 System.out.println("this is static method");
		
	}

}
