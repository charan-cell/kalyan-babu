package cis.thread;

public class thread1 {
	
	
	public  synchronized  void wammount(){
		
		for(int i=1;i<=20;i++) {
		
		System.out.println(i+"------withdraw ammount"+Thread.currentThread().getName());
		}
	}

	public static void main(String[] args) {
		
		thread1 n=new thread1();
		thread1 n1=new thread1();
		
		Thread t=new Thread() {
			public void run() {
				n.wammount();
			}
		};
		t.start();
		
		Thread t1=new Thread() {
			public void run() {
				n1.wammount();
			}
			
		};
		t1.start();
		
	}

}
