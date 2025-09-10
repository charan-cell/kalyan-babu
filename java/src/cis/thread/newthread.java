package cis.thread;

public class newthread implements Runnable {
	
	
	
	public void m1() {
		System.out.println("withdraw method");
	}
	
	public void m2() {
		System.out.println("deposit method");
	}
	
	
	public void run() {
		
		//for(int i=1;i<=20;i++)
		
		System.out.println(Thread.currentThread().getName());
		m1();
		m2();
		
	}

	public static void main(String[] args) {
		newthread n=new newthread();
		
		Thread t=new Thread(n);
		t.start();
		
		//Thread t1=new Thread(n);
		//t1.start();
		

	}

}
