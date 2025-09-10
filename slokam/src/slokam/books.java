package slokam;

public class books {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double bill=120;
		double discount1,discount2;
		discount1=bill/100*20;
		discount2=bill/100*40;
		double fbill;
		if(bill>=100)
		{
			fbill=bill-discount1;
			System.out.println(discount1);
			System.out.println(fbill);
		}
		else 
		{
			fbill=bill-discount2;
			System.out.println(discount2);
			System.out.println(fbill);
		}
		

	}

}
