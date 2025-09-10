package com.collec;

import java.util.LinkedList;

public class two {

	public static void main(String[] args) {
	    
		
		LinkedList k=new LinkedList();
		k.add(23);
		k.add("siva");
		k.add(78);
		k.add(98.99);
		k.add(89);
		k.add(78);
		k.add(null);
		
		k.addFirst("cherry");
		k.addLast("chiru");
		System.out.println(k);
		System.out.println(k.size());
		System.out.println(k.remove(3));
		System.out.println(k);

	}

}
