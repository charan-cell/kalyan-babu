package com.collec;


import java.util.Enumeration;
import java.util.Vector;


public class enumrator {

	public static void main(String[] args) {
		
		Vector b=new Vector ();
		b.add(98);
		b.add(56);
		b.add(78);
		b.add(76);
		b.add(76);
		
		Enumeration data= b.elements();
		while(data.hasMoreElements()) {
			System.out.println(data.nextElement());
		}
		
		
		
	}

}
