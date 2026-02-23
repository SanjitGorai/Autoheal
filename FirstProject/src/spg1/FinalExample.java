package spg1;

 class Test{
	 int a=10;
	 void m2() {
		System.out.println("this is methode for Test-1");
	}
}

class Test1 extends Test{
	int b=10;
	void m1() {
		System.out.println("this is methode for Test-2");
	}
}
class Test2 extends Test1{
	int c=10;
	void m3() {
		System.out.println("this is methode for Test-3");
	}
}

public class FinalExample {

	 static public void main(String[] a) {
	
		 Test2 obj=new Test2();
		 System.out.println(obj);
	}
	
}
