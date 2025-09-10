package slokam;

public class hotel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String ftype="veg";
		String forder="curd";
		switch(ftype) {
		case "nonveg":System.out.println("welcome to nonveg");
			switch(forder) {
			case "chicken":System.out.println("chicken biryani rs280");
			break;
			case "mutton":System.out.println("mutton biryani rs 380");
			break;
			default : System.out.println("no order found");
			}
		break;
		case "veg":System.out.println("welcome to veg");
			switch(forder) {
			case"panner":System.out.println("panner biryani rs180");
			break;
			case"curd":System.out.println("curd rice rs100");
			break;
			default:System.out.println("no items found");
			}
		
		break;
		default:System.out.println("no items found");
		}
	}

}
