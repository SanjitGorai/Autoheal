package spg;
class Shape{
	void show() {
		System.out.println("can't say the type shape");
	}
}

class square extends Shape{
	void show() {
		super.show();
		System.out.println("Square Shape");
	}
}
public class Demo {
	public static void main(String[] args) {
		Shape s = new square();
		s.show();
		
	}

}
