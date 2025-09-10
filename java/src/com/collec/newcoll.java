package com.collec;

import java.util.*;


public class newcoll {

	public static void main(String[] args) {
		
		
		
		Map<Integer,String> m=new HashMap<>();
		m.put(12345, "cherry");
		m.put(996350, "vali");
		m.put(996317, "anu");
		m.put(630541, "rohi");
		
		
		
		System.out.println(m.entrySet());
		Set<Integer> k=m.keySet();
		for(Integer key:k) {
			System.out.println(key);
		}
		System.out.println("------------------");
		Collection<String> j=m.values();
		for(String keys:j) {
			System.out.println(keys);
		}
		for(Integer keys:k) {
			System.out.println(keys+"--------"+m.get(keys));
		}
		
		m.remove(12345);
		System.out.println(m);
		
		System.out.println(m.containsKey(996317));
		System.out.println(m.containsKey(630541));
		System.out.println(m.containsKey(960377));
		
		System.out.println(m.containsValue("vali"));
		System.out.println(m.containsValue("hello"));
		System.out.println(m);
		
		m.replace(630541, "hyd");
		System.out.println(m);
		System.out.println(m.entrySet());
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		/*ArrayList a=new ArrayList<>();
		a.add("rohi");
		a.add("viganan");
		
		
		LinkedList l=new LinkedList<>();
		l.add("charan");
		l.add("naidu");
		l.add("hello");
		l.add("uthe");
		l.add(2,"pora");
		l.add(3,a);
		l.addAll(l);
		
		System.out.println(l);
		System.out.println(l.get(4));
		System.out.println(l.contains("hello"));
		l.remove(3);
		System.out.println(l);
		l.addFirst("list");
		l.addLast("lastlist");
		System.out.println(l);
		
		
		
		
		
		
		
		
		
		
		
		
		/*Vector v1=new Vector<>();
		v1.add("suresh");
		v1.add("ramesh");
		
		
		
		
		Vector v=new Vector<>();
		v.add("cherry");
		v.add("konda");
		v.add("pavan");
		v.add("oppo");
		v.add("cherry");
		v.add("konda");
		v.add("pavan");
		v.add("oppo");
		v.add("cherry");
		v.add(v1);
		v.addAll(v1);
		
		
		
		
		
		System.out.println(v);
		System.out.println(v.size());
		System.out.println(v.capacity());
		System.out.println(v.remove(3));
		System.out.println(v);
		
		
		Set se=new HashSet();
		se.add("charan");
		se.add("zaa");
		se.add("anil");
		System.out.println(se);*/
		
		
		
		
		}

}
