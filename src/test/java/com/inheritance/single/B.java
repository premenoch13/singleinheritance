package com.inheritance.single;

public class B extends A {
	
	
private void comName() {

	System.out.println("greenstech");
	
}		
		
private void comPhoneNo() {
	
	System.out.println("123456789");
	
	
	
}
	public static void main(String[] args) {
		
		B b = new B();
		b.comName();
		b.comPhoneNo();
		
		A a = new A();
		a.empId();
		a.employeeName();
		
		
		
		
		
		
		
	}
	
	

}
