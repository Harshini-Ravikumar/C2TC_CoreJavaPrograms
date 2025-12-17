package com.tnsif.oopsconcept;

//Animal - cat,dog,lion,tiger

public class EncapsulationDemo {
	
	//instance variable
	private String name;
	private int no_of_legs;
	private String nature;
	
	
	
	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public int getNo_of_legs() {
		return no_of_legs;
	}



	public void setNo_of_legs(int no_of_legs) {
		this.no_of_legs = no_of_legs;
	}



	public String getNature() {
		return nature;
	}



	public void setNature(String nature) {
		this.nature = nature;
	}

	@Override
	public String toString() {
		return "EncapsulationDemo [name=" + name + ", no of legs=" + no_of_legs + ", nature=" + nature + "]";
	}
	

	
	
	
}