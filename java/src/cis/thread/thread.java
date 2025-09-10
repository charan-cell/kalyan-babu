package cis.thread;


public class thread {
	
	
	public  static synchronized void withdrawl() {
		
		for(int i=1;i<=20;i++) {
			
		try {
			Thread.sleep(1000);
		
		System.out.println("static with draw"+Thread.currentThread().getName());
		}catch (Exception e) {
			System.out.println();
		}
		}
	}
	
	public synchronized void deposit() {
		for(int i=1;i<=20;i++) {
			try {
				Thread.sleep(1000);
			
		System.out.println(" syc deposit"+Thread.currentThread().getName());
			}catch (Exception e) {
			System.out.println();
		}
		}
	}
	
	public   void m1() {
		for(int i=1;i<=20;i++) {
			try {
				Thread.sleep(1000);
			
		
		System.out.println(" normal m1"+Thread.currentThread().getName());
		}catch (Exception e) {
			System.out.println();
		
		}
		
	}
	}

	public static  void main(String[] args) {
		
		thread v=new thread();
		//thread v1=new thread();
		//thread v2=new thread();
		
		Thread t=new Thread() {
			public void run() {
				v.withdrawl();
				v.deposit();
			}
			
		};
		t.start();
		
		Thread t1=new Thread() {
			public void run() {
				
			}
			
		};
		t1.start();
		
		Thread t2=new Thread() {
			public void run(){
				v.m1();
			}
		};
		t2.start();
		
	}

}
