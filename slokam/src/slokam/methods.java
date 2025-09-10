package slokam;

public class methods {
	
	int classname(String name) {
		
		String[]n= {"no match","charan","amma","nanna","rohini","ammi"};
		int[]p= {0,98989876,98765432,456456456,765765765,876876876};
		int index=0;
		
		for(int i=0;i<n.length-1;i++) {
	
			if(name.equals(n[i])){
				System.out.println("name------"+i);
				System.out.println(n[i]);
				index=index+i;
				
				
				
			}
			
			
			
		}
	
		
		
		
		
		return p[index];
	}
	
	
	
	
	public static void main(String[] args) {
	methods m=new methods();
	int h=m.classname("charan");
	System.out.println(h);
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	/*int classname(String name) {
		
		String[]p= {"no match","charan","amma","nanna","konda","pavan"};
		int[]ph= {0,878798768,98987675,9898765,98989876,989898768};
		
		int index=0;
		for(int i=0;i<=p.length-1;i++) {
			if(name.equals(p[i])) {
				System.out.println("number-----"+i);
				System.out.println(p[i]);
				index=index+i;
			}
			
			
		}
			
		
		
	
		return ph[index];
	}
	
		
		
		public static void main(String[] args) {
			
			methods m=new methods();
			int n=m.classname("amma");
			System.out.println(n);*/
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	/*String[] n= {"no match","charan","mouni","hari","rohith"};
	int[]ph= {0,989876987,878787654,87876576,989876543};
	
	
	int index=0;
	for(int i=0;i<=n.length-1;i++) {
		if(name.equals(n[i])) {
			System.out.println("name ------"+i);
			System.out.println(n[i]);
			index=index+i;
		}
	}
		
		
		
		return ph[index];
		
	}
	
	

	public static void main(String[] args) {
		methods m=new methods();
		int i=m.classname("mouni");
		System.out.println(i);*/

	}

}
