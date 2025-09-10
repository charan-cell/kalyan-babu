package com.collec;

import java.util.ListIterator;
import java.util.Vector;

public class listiter {

	public static void main(String[] args) {
		
		
		Vector b=new Vector ();
		b.add(98);
		b.add(56);
		b.add(78);
		b.add(76);
		b.add(79);
		
		ListIterator data=b.listIterator();
		while(data.hasNext()) 
		{
			Integer k=(Integer)data.next();
			if(78==k) {
				data.add(66);
				
			}
		}
		System.out.println(b);
	}

}
