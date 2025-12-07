package com.Practice;

public class Employee {
	
	int eid;
	double salary;
	String name;
	String designation;
	public Employee(String name,int eid,double salary,String designation) {
	
		this.name=name;
		this.eid=eid;
		this.salary=salary;
		this.designation=designation;
	}
	
	public void work() {
		System.out.println(name+" is working as "+designation);
	}
	public static void display(Employee e) {
		System.out.println("name ->"+e.name);
		System.out.println("eid ->"+e.eid);
		System.out.println("salary->"+e.salary);
		System.out.println("designation->"+e.designation);
		e.work();
		 
		
	}
	
}
