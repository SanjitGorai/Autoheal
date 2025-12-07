package com.Practice;

public class FinallyBlockExecute {

	public static void main(String[] args) {
			System.out.println("main started");
			if(10<5) {
				throw new ArithmeticException();
				
			}
			System.out.println("Main ended");
	}

}
