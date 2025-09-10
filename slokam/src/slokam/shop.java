package slokam;

public class shop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double bill=105;
		double discount1,discount2;
		discount1=(bill/100)*10;
		discount2=(bill/100)*20;
		double fbill;
		if(bill<=110.0) {
			fbill=bill-discount1;
			System.out.println(discount1);
			System.out.println("your ammount"+" "+fbill);
		}
		else {
			fbill=bill-discount2;
			System.out.println(discount2);
			System.out.println("your ammount"+" "+fbill);
		}
		

	}

}
