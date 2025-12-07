package spg;

class A{
	int a=10;
	void show() {
		System.out.println(a);
	}
}

class B extends A{
	int b=20;
	void show() {
		System.out.println(b);
	}
}

class C extends A{
	int c=30;
	void show() {
		System.out.println(c);
	}
}
public class Driver {
	public static void main(String[] args) {
		A obj=new B();
		obj.show();
		
		
		
		
	}

}
