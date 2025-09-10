package com.clonee;

public class employeee implements Cloneable {
	
	
	private int eid;
	private String ename;
	private double esal;
	private String edeg;
	private dept dep;
	
	
	public dept getDep() {
		return dep;
	}
	public void setDep(dept dep) {
		this.dep = dep;
	}
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public double getEsal() {
		return esal;
	}
	public void setEsal(double esal) {
		this.esal = esal;
	}
	public String getEdeg() {
		return edeg;
	}
	public void setEdeg(String edeg) {
		this.edeg = edeg;
	}
	
	public employeee clone() {
		employeee emp=null;
		try {
			emp= (employeee) super.clone();
		} catch (CloneNotSupportedException e) {
			
			e.printStackTrace();
		}
		return emp;
	}
	

}
