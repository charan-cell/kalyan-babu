package slokam;

public class stringmethods {

	public static void main(String[] args) {
		
		/*String h="   kcharank   ";
		
		int a=h.length();
		System.out.println(a);
		
		char c=h.charAt(3);
		System.out.println(c);
		
		int b=h. indexOf("k");
		System.out.println(b);
		
		int d=h.lastIndexOf("k");
		System.out.println(d);
		
		boolean e=h.startsWith("k");
		System.out.println(e);
		
		if (Character.isLetter(ch)) {
                letters.append(ch);
		
		String ic=h.toLowerCase();
		System.out.println(ic.trim());
		
		String uc=h.toUpperCase();
		System.out.println(uc.trim());*/
		
		
		String input="123456789ASBNVHRNBCbvcjmhfsn@#%$^&*";
		
		stringmethods value=new stringmethods();
		stringmethods character=new stringmethods();
		stringmethods specialcharacter=new stringmethods();
		
		for(char ch: input.toCharArray()) {
			
			if(Character.isvalue(ch)) {
				value.append(ch);
				
			}
	
			
		}
		
		
		

	}

}
