package com.collec;

import java.util.Iterator;
import java.util.Vector;

public class iterator {

	public static void main(String[] args) {
		
		
		Vector b=new Vector ();
		b.add(98);
		b.add(56);
		b.add(78);
		b.add(76);
		b.add(79);
		
		Iterator data =b.iterator();
		while(data.hasNext()) {
			Integer k=(Integer) data.next();
			if(k==78) {
				data.remove();
				
			}else {
				System.out.println(k);
			}
		
		}
		System.out.println(b);

	}

}
