package com.clonee;

public class test {

	public static void main(String[] args) {
		
		employeee b=new employeee();
		b.setEid(1);
		b.setEname("charan");
		b.setEsal(99.89);
		b.setEdeg("se");
		
		dept d=new dept();
		d.setDid(2);
		d.setDname("cherry");
		b.setDep(d); 
		
		
		
		
		System.out.println("before clone");
		System.out.println("----------------"+b);
		System.out.println("original"+"------"+b.getEid()+"--"+b.getEname()+"--"+b.getEsal()+"--"+b.getEdeg()+"--"+d.getDid()+"--"+d.getDname());
		
		System.out.println("---------------------");
		
		employeee b1=new employeee();
		System.out.println(b1);
		
		b1=b.clone();
		b1.setEid(3);
		b1.getDep().setDname("vali");
		
		System.out.println("clone"+"---"+b1.getEid()+"--"+b1.getEname()+"--"+b1.getEsal()+"--"+b1.getEdeg()+"--"+d.getDid()+"--"+d.getDname());
		System.out.println(b1);
		
		b1.getDep().setDid(6);
		
		
		System.out.println(b.getEid()+"--"+b.getEname()+"--"+b.getEsal()+"--"+b.getEdeg()+"--"+d.getDid()+"--"+d.getDname());
		System.out.println(b1.getEid()+"--"+b1.getEname()+"--"+b1.getEsal()+"--"+b1.getEdeg()+"--"+d.getDid()+"--"+d.getDname());
		
		
		
		

	}

}
