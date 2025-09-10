package com.collec;

import java.util.ArrayList;

public class one {

	public static void main(String[] args) {
		
		
		ArrayList k=new ArrayList();
		k.add(98);
		k.add("cherry");
		k.add(98.76);
		k.add("btech");
	    k.remove(2);
	    
	    ArrayList k1=new ArrayList<>();

	    k1.add("charan");
	    k1.add("mamm");
	    k1.add(k);
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
		System.out.println(k);
		System.out.println(k.add(89));
		//System.out.println(k.contains(90));
		k.add(2,"pova");
		System.out.println(k.add(1));
		k.remove("pavan");
		System.out.println(k.remove(2));
		System.out.println(k); 
		k.remove(3);
		System.out.println(k);
		k.contains("cherry");
		System.out.println(k);
		System.out.println(k.addAll(k1));
		System.out.println(k1);

	}

}
