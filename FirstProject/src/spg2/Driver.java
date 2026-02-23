package spg2;
interface I1{
	int x=100;
	void m1(); 
}
interface I2 extends I1{
	int y=200;
	void m2();
}


public class Driver implements I1,I2{ 
	public void m1() {
		System.out.println(x);
	}
	public void m2() {
		System.out.println(y);
	}
	 int a=400;
	 void m4() {
		System.out.println(a);
	}
	public static void main(String[] args) {
		Driver d=new Driver();
		d.m1();
		d.m2();
		d.m4();
		
	}
}
