package spg;

class Animal{
	String color="white";
	Animal(){
		System.out.println(color);
	}
}

class Dog extends Animal{
	String color="black";
	Dog(){
		System.out.println(color);
	}
}

class Cat extends Dog{
	String color="brown";
	Cat(){
		System.out.println(color);
		
		
		
	}
}

public class Driver1 {

	public static void main(String[] args) {
		
		Cat d=new Cat();
		
	}

}
