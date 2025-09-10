package cis.thread;

public class parent {
	
	public void Start() {
		System.out.println("start method"+"---------"+Thread.currentThread().getName());
		run();
	}
	
	public void run() {
		System.out.println("run method"+"-----------"+Thread.currentThread().getName());
		for(int i=1;i<=10;i++) {
			System.out.println("parent class"+i);
		}
	}

}
