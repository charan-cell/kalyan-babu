package slokam;

public class shopkeeper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double bill=150;
		double discount1,discount2;
		discount1=bill/100*20;
		discount2=bill/100*30;
		double fbill;
		if(bill<=130) {
			fbill=bill-discount1;
			System.out.println(discount1);
			System.out.println("your ammount"+" "+fbill);
		}
		else {
			fbill=bill-discount2;
			System.out.println(discount2);
			System.out.println("your ammounr"+" "+fbill);
		}
		

	}

}
