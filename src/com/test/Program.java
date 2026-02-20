package com.test;

interface A{
	default void m1() {
		System.out.println("A.m1()");
	}
}

interface B{
default void m2() {
		System.out.println("B.m1()");
	}
}

public class Program implements A,B{

	public static void main(String[] args) {
		Program p = new Program();
		p.m1();
		
	}

	@Override
	public void m1() {
		// TODO Auto-generated method stub
		B.super.m2();
	}
	
	

}
