package com.collec;

import java.util.HashMap;

public class map1 {

	public static void main(String[] args) {
	
		
		HashMap<String, Integer> m=new HashMap();
		m.put("charan",101);
		m.put("cherry",102);
		m.put("konda",103);
		m.put("pavan",104);
		
		System.out.println(m);
		
		System.out.println(m.get("cherry"));
		System.out.println(m.isEmpty());
		System.out.println(m.remove("konda"));
		
		System.out.println();
		
		System.out.println(m);
		
		

	}

}
