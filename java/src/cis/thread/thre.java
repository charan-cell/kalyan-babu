package cis.thread;

public class thre {
	
	
	public void m1() {
		for(int i=0;i<=10;i++) {
			
			try {
				Thread.sleep(700);
				System.out.println(Thread.currentThread().getName()+"----first loop------"+i);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
		}
	
	synchronized (thre.class) {
		
	
	for(int i=0;i<=10;i++) {
		try {
			Thread.sleep(800);
			System.out.println(Thread.currentThread().getName()+"---second loop------"+i);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}	
	}
	}

	public static void main(String[] args) {
		
		thre n=new thre();
		
		Thread t=new Thread() {
			public void run() {
				n.m1();
				
			}
			
		};
		t.start();
		
		Thread t1=new Thread() {
			public void run() {
				n.m1();
			}
			
		};
		t1.start();
	}

}
