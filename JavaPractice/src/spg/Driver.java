package spg;

class A{
	static int a=10;
	static void show() {
		System.out.println(a);
	}
}

class B extends A{
	static int b=20;
	static void show() {
		System.out.println(b);
	}
}

class C extends A{
	static int a=30;
	static void show() {
		System.out.println(a);
	}
}
public class Driver {
	public static void main(String[] args) {
		C obj=new C();
		obj.show();
		//System.out.println(obj.a);
		
		
		
		
	}

}
