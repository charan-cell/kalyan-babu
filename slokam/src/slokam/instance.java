package slokam;

public class instance {
	void ds(double bill,double dis) {
		System.out.println("cost of the product "+bill);
		System.out.println("dis of the product "+dis);
		
		double fvalue=(bill/100)*dis;
		double fbill=bill-fvalue;
		
		System.out.println("bill ammount"+bill);
		System.out.println("dis ammount"+fvalue);
		System.out.println(bill-fvalue);
		System.out.println("total cost of product "+fbill);
	}
		
		public static void main(String[] args) {
			double bill=26000;
			instance c=new instance();
			
			if(bill>=0 && bill<=9999) {
				double dis=10;
				c.ds(bill, dis);
				
			}
			else if(bill>=10000 && bill<=19999) {
				double dis=20;
				c.ds(bill, dis);
			}
			else if(bill>=20000 && bill<=29999) {
				double dis=30;
				c.ds(bill, dis);
			}
			else {
				double dis=40;
				c.ds(bill, dis);
			}
		
		 

	}

}

