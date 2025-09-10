package com.collec;


import java.util.LinkedHashSet;

public class five {

	public static void main(String[] args) {
		
		
		LinkedHashSet h= new LinkedHashSet();
		h.add("siva");
		h.add(90);
		h.add(78);
		h.add(90.87);
		h.add(null);
		h.add(76.32);
		h.addAll(h);
		h.add(null);
		
		System.out.println(h);
		System.out.println(h.size());
		h.add(80);
		System.out.println(h);
		System.out.println();
	}

}

