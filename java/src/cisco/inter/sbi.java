package cisco.inter;

public class sbi implements cibil   {

	@Override
	public double roi(double ammount) {
		double roint=25;
		if(roint>=cibil.u) {
		double value=(ammount*roint)/100;
		return value;
		}else {
			System.out.println("no loan process to be held");
			return 0.0;
		}
		
	}
	public double loan(double ammount) {
		double inte=16;
		if(inte>=cibil.u) {
		double val=(ammount*inte)/100;
		return val;
	}else {
		System.out.println("this is unable to process");
		return 0.0;
	}
	}
}
