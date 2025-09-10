package cis.thread;

public class test extends Thread {
	
	public void run() {
		
		System.out.println("run method------------------------------------"+"--------"+Thread.currentThread().getName());
		for(int i=1;i<=50;i++) {
			System.out.println("run method--------------------"+i+Thread.currentThread().getName());
		}
		for(int i=1;i<=500;i++) {
			System.out.println("stary method-------------------"+i);
		}
	}
	
	
	public static void main(String[] args) {
		
		System.out.println("main method"+"--------"+Thread.currentThread().getName());

		test t=new test();
		t.start();
		for(int i=1;i<=1000;i++) {
			System.out.println("main method"+i);
		}
		
		
	}

}
