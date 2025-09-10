package villu;

public class test {
	
	public static void main(String[] args) {
		
		
		
		String s="1,cherry,22,87.98,btech";
		
		String[] d=s.split(",");
		
		
		int sid=Integer.valueOf(d[0]);
		String sname=d[1];
		int sage=Integer.valueOf(d[3]);
		double smarks=Double.valueOf(d[4]);
		String sqal=d[5];
		System.out.println(d[0]);
		System.out.println(d[1]);
		System.out.println(d[2]);
		System.out.println(d[3]);
		System.out.println(d[4]);
		
		
	}

}
