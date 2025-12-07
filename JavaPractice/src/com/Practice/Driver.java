package com.Practice;

public class Driver {
	
	
	public static void main(String[] args) {
		Employee e1=new Employee("Kunal", 1, 80000.00, "Software Tester");
		Employee e2=new Employee("Shreyas", 2, 100000.00, "Manager");
		Employee e3=new Employee("Saran", 3, 150000.00,"TL");
		Employee.display(e1);
		System.out.println("--------------------------------------");
		Employee.display(e2);
		Employee.display(e3);

	}

}
