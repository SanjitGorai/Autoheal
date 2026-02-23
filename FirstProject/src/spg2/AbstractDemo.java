package spg2;
abstract class A{ 
   abstract public void test();//abstract method 
   void test1() {
		System.out.println("Concreate method");
	}
}

public class AbstractDemo extends A{
	
	public void test() {
		System.out.println("this is abstract method");
	}
	
	
	public static void main(String[] args) {
		AbstractDemo obj=new AbstractDemo();
		
		obj.test();
		obj.test1();
		
	}

	}


