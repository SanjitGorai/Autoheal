package com.Practice;

public class MehodOverLoading {

	static  int a=10;
	static  int b=20;
	static String c="Wire";
	public void main() { //1
		
		System.out.println(c+a+b);
	}
	public  void main(int x,int y) { //2
		System.out.println(x+y);
		main();
	}

	public static double  main(double x,int y) 
	{ //3
		double c = x+y;
		System.out.println(c);
		return c;
	}
	static double d = main(10.4, 6);
	public static void main(String[] a) {
		System.out.println("Main started");
		MehodOverLoading me = new MehodOverLoading();
		me.main();
	}
	
}
