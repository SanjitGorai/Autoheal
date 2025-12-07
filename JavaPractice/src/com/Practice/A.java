package com.Practice;

public class A {

	int accno;
	String name;
	double amount;
	String desi;
	
	void setAccno(int acc) {
		accno=acc;
		//System.out.println(accno);
	}
	int getAccno() {
		return accno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getDesi() {
		return desi;
	}
	public void setDesi(String desi) {
		this.desi = desi;
	}
}