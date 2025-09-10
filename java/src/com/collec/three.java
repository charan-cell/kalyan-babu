package com.collec;

import java.util.Vector;

public class three {

	public static void main(String[] args) {
		
		
		
		
	
		Vector v=new Vector();
		v.add(24);
		v.add(87);
		v.add(67);
		v.add(46);
		v.add("cherry");
		v.add(1,78);
		v.add(87);
		v.add(23);
		v.add(2,78);
		v.add(null);
		v.addAll(v);
		
		System.out.println(v);
		System.out.println(v.size());
		System.out.println(v.isEmpty());
		System.out.println(v.remove(4));
		System.out.println(v);
		


	}

}
