package cisco.inter;

public class hdfc implements cibil {
	
	public double roi(double ammount) {
		double roint=26;
		
		if(roint>=cibil.u) {
		double value=(ammount*roint)/100;
		return value;
	}else {
		System.out.println("no loan for hdfc users");
		return 0.0;
	}
	}

	@Override
	public double loan(double ammount) {
		// TODO Auto-generated method stub
		return 0;
	}

}
