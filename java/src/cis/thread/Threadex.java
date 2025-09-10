package cis.thread;

public class Threadex extends Thread{
	
	public void run() {
	for(int i=0;i<=10;i++) 
		System.out.println("this is thread"+i+Thread.currentThread().getName());
	}
	public static void main(String[] args) {
		
		Threadex t1=new Threadex();
		t1.start();
		
		
		
	}
}