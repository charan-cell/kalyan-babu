package com.collec;

import java.util.HashMap;

public class map2 {

	public static void main(String[] args) {
		
		
		HashMap<empl,Integer> m=new HashMap<>();
		
		m.put(new empl(1,"charan",99.89), 101);
		m.put(new empl(2,"bandi",87.76), 102);
		m.put(new empl(3,"harish",78.90), 103);
		m.put(new empl(4,"villan",65.90), 104);
		m.put(new empl(5,"konda",98.99),105);
		
		
		System.out.println(m);
		

	}

}
