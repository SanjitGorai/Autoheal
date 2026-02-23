package spg1;
class A{
	static int a;
	int i;
	A(){
		System.out.println("From A()");
	}
}
class B extends A{
	static int b;
	int j;
	B(){
		System.out.println("From B()");
	}
}
class C extends B{
	static int c;
	int k;
	C(){
		System.out.println("From C()");
	}
}
public class Driver {
	public static void main(String[] args) {
		C obj=new C();

	}

}
