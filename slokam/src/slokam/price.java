package slokam;

public class price {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double units=220;
		 int price=4;
		if(units<=100 ) {
			System.out.println("slab--1");
			price=4;
			double bill=units*price;
			System.out.println(bill);
		}
		else if(units>=101 && units<=200) {
			System.out.println("slab--2");
			price=8;
			double bill=(units-100)*price+400;
			System.out.println(bill);
		}
		else if(units>=201 && units<=300 ) {
			System.out.println("slab--3");
			price=20;
			double bill=(units-200)*price+1200;
			System.out.println(bill);
		}
		else {
			System.out.println("slab--4");
		}
		
	}

}


