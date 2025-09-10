package com.clonee;

public class dept implements Cloneable {
	private int did;
	private String dname;
	
	
	public int getDid() {
		return did;
	}
	public void setDid(int did) {
		this.did = did;
	}
	public String getDname() {
		return dname;
	}
	public void setDname(String dname) {
		this.dname = dname;
	}
	
	public dept clone() {
		dept dep=null;
		try {
			dep= (dept) super.clone();
		} catch (CloneNotSupportedException e) {
			
			e.printStackTrace();
		}
		return dep;
	}
	
	

}
