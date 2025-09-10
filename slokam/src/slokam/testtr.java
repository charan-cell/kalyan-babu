package slokam;

public class testtr {
	void addemployee(employee[] emp) {
		for(int i=0;i<=emp.length-1;i++) {
			System.out.println(emp[i].sid+"--"+emp[i].sname+"---"+emp[i].ssal+"---"+emp[i].sdegn);
		}
	}
	
	
	
	
	
	
	
	public static void main(String[] args) {
		
		testtr t=new testtr();
		
		employee e1=new employee();
		e1.sid=1;
		e1.sname="charan";
		e1.ssal=98.99;
		e1.sdegn="sf";
		
		employee e2=new employee();
		e2.sid=2;
		e2.sname="pavan";
		e2.ssal=87.98;
		e2.sdegn="sse";
		employee e3=new employee();
		e3.sid=3;
		e3.sname="konda";
		e3.ssal=98.32;
		e3.sdegn="ssse";
		
		employee[] emp= {e1,e2,e3};		
		t.addemployee(emp);
		
		
		
	
	
	
	
	
		
	
	
	
	/*void addemployee(employee[] emp) {
		
		for(int i=0;i<=emp.length-1;i++) {
			System.out.println(emp[i].sid+"--"+emp[i].sname+"---"+emp[i].ssal+"---"+emp[i].sdegn);
		}
		
		
	}

	public static void main(String[] args) {
		
		testtr b=new testtr();
		
		employee e1=new employee();
		
		employee e2=new employee();
		e2.sid=2;
		e2.sname="cha";
		e2.ssal=94.98;
		e2.sdegn="ssf";
		employee e3=new employee();
		e3.sid=3;
		e3.sname="chee";
		e3.ssal=93.98;
		e3.sdegn="sssf";
		
		employee[]emp= {e1,e2,e3};
		b.addemployee(emp);*/
		
	
		
		

	}

}
