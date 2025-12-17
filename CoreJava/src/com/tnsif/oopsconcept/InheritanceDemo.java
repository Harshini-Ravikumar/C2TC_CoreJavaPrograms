package com.tnsif.oopsconcept;

class Animal1{
	
	String name;
	
	//Constructor - to initialise the value
	
	Animal1(String name){
		this.name = name;
	}
	
	
	void display() {
		System.out.println("Animal name: "+name);
	}
	
}


class Dogs extends Animal1{
	
	String breed;
	
	Dogs(String name, String breed){
		super(name);
		this.breed = breed;
	}
	
	void showDetails() {
		display();
		System.out.println("Dog breed is: "+breed);
	}
}

//multilevel -- continuous inheritance

class GrandParent {
	
	void gp() {
		System.out.println("Grand Parent Class");
	}
	
}


class Parent extends GrandParent{
	
	void p() {
		System.out.println("Parent Class");
	}
	
}

class Child1 extends Parent{
	
	void c() {
		System.out.println("Child Class");
	}
	
}

//Hierarical inheritance -- one parent more childs

class Subject{
	void allSubject() {
		System.out.println("States all subjects");
	}
}

class Maths extends Subject{
	void onlyMath() {
		System.out.println("shows only math");
	}
}

class Science extends Subject{
	void onlyScience() {
		System.out.println("shows only Science");
	}
}

//mulitple inheritance


/*
 * class A{ //Parent 1
 * 
 * }
 * 
 * class B{ //parent 2
 * 
 * }
 * 
 * class C extends A,B {
 * 
 * }
 */

/* interface A{
	
}

interface B{
	
}

class C extends A,B
{
	
} */


public class InheritanceDemo {

	public static void main(String[] args) {

		
		//single
		
		Dogs d = new Dogs("Chop","Rottweiler");
		d.showDetails();
		
		//Multilevel
		Child1 c = new Child1();
		c.gp();
		c.p();
		c.c();
		
		Parent p = new Parent();
		p.gp();
		p.p();
		
		
		//hierarchical
		
		Maths m = new Maths();
		m.allSubject();
		m.onlyMath();
		
		
		Science s = new Science();
		s.allSubject();
		s.onlyScience();
		
		/*
		 * Subject ss = new Subject(); ss.allSubject();
		 */
		
		
	}

}
