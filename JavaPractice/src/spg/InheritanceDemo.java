package spg;

class Bank{
	double roi() {
		return 0;
	}
}

class ICICI extends Bank{
	double m1() {
		
		return 10.5;
	}
}
class SBI extends Bank{
	double m1() {
		return 11.5;
	}
}


public class InheritanceDemo {
	
	public static void main(String[] args) {
		
		Bank b=new SBI();
		System.out.println(b.roi());
		
	    SBI sbi=new SBI();
	    System.out.println(sbi.m1()); 
	    System.out.println(sbi.m1());
		
	}

}
