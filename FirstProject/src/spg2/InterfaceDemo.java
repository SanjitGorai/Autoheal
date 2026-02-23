package spg2;
interface Shape{
	int length=10; //final static 
	int width=20;
	
	void circle(); //abstract method
	
	
//	default void square() {  //default method
//		System.out.println("This is square - default method");
//	}
//	static void rectangle() { //static  method
//		System.out.println("This is rectangle - Static method");
//	}
	
}

public class InterfaceDemo implements Shape{
   public void circle() {
    	System.out.println("This is circle - abstract method");
    }
	public static void main(String[] args) {
		InterfaceDemo obj = new InterfaceDemo();
		
		
		
	}

}
