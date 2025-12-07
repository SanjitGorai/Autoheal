package com.Practice;

public class ShreyasException extends RuntimeException{

	public static void main(String[] args) {
		System.out.println("main started");
		if(10>5) {
			throw new ShreyasException();
		}
		System.out.println("Main ended");
	}

}
