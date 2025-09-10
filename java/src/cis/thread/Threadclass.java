package cis.thread;

public class Threadclass extends Thread{
	
	public void run() {
		System.out.println("this is run method"+Thread.currentThread().getName());
	}
	
	
	public static void main(String[] args) {
		
		Threadclass t1=new Threadclass();
		t1.start();
		
	}

}
