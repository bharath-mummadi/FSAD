package intrest;


class Bank {
	    double getInterestRate() {
	        return 8.0;
	    }
	}

	class SBI extends Bank {
	    double getInterestRate() {
	        return 12.0;
	    }
	}

	class HDFC extends Bank {

	    double getInterestRate() {                   
	        return 8.0;
	    }
	}

	public class methodoverridding {
	    public static void main(String[] args) {

	        Bank b1 = new SBI();
	        Bank b2 = new HDFC();

	        System.out.println("SBI Interest Rate: " + b1.getInterestRate() + "%");
	        System.out.println("HDFC Interest Rate: " + b2.getInterestRate() + "%");
	    }
	}