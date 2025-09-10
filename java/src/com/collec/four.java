package com.collec;

import java.util.HashSet;

public class four {

	public static void main(String[] args) {
		
		HashSet h1=new HashSet();
		h1.add("murthi");
		h1.add("charan");
		h1.add(90);
	
		HashSet h=new HashSet();
		
		h.add("cherry");
		h.add("vammu");
		h.add("dumbu");
		h.add("hello");
		h.add(90);
		h.add(98);
		
		


		h.add(h1);
		
		System.out.println(h);
		System.out.println(h.size());
		System.out.println(h.remove(90));
		System.out.println(h.size());
		
	}

}
