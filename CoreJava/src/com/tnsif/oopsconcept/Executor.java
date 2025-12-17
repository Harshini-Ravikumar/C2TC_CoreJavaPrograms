package com.tnsif.oopsconcept;

public class Executor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		EncapsulationDemo ED1 = new EncapsulationDemo();
		ED1.setName("cat");
		ED1.setNo_of_legs(4);
		ED1.setNature("domestic");
		
		System.out.println(ED1);
		
		Executor e1 = new Executor();
		System.out.println(e1);
		
		EncapsulationDemo ED2 = new EncapsulationDemo();
		ED2.setName("lion");
		ED2.setNo_of_legs(4);
		ED2.setNature("wild");
		
		System.out.println(ED2);
		
		Executor e2 = new Executor();
		System.out.println(e2);
		
		EncapsulationDemo ED3 = new EncapsulationDemo();
		ED3.setName("snake");
		ED3.setNo_of_legs(0);
		ED3.setNature("wild");
		
		System.out.println(ED3);
		
		Executor e3 = new Executor();
		System.out.println(e3);

	}

}
