package com.Practice;

public class StaticBlock {

	public static void main(String[] args) {
		StaticBlock obj=new StaticBlock();
		StaticBlock obj1=new StaticBlock();
		int a=10;
		System.out.println(a);

	}

	 {
		int a=20;
		System.out.println(a);
	}
	 
	static {
		System.out.println("inside static block");
	
	 }
}
