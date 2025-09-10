 package cis.thread;

public class dead {
	
	final String boy="charan";
	final String girl="cherry";
	
	public void m1() {
		System.err.println(Thread.currentThread().getName()+"----boy");
		
		synchronized (boy) {
			System.out.println("this is m1 method girl");
	
		}
		synchronized (girl) {
			System.out.println("this is m2 method");
			
		}
		
	}
	public void m2() {
		System.out.println(Thread.currentThread().getName()+"----girl");
		
		synchronized (girl) {
			System.out.println("this is m2 method");
			
		}
		synchronized (boy) {
			System.out.println("this is m1 method girl");
			
		}
	}

	public static void main(String[] args) {
		
		dead d=new dead();
		
		Thread t=new Thread() {
			
			public void run() {
				d.m1();
			}
		};
		t.start();
		
		Thread t1=new Thread() {
			public void run() {
				d.m2();
			}
		};
		t1.start();
		
		

	}

}
