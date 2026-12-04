package com.learning.entity;

//yeh entity ha jisse hum save karvana chate ha
public class Employee {
	
	private int id;
	private String name,gender;
	private int salary;
	
	
//	 no parameterized constructor
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
//	 create parameterized constructor
	public Employee(int id, String name, String gender, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.salary = salary;
	}


//	getter setter for all parameter
	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getGender() {
		return gender;
	}


	public void setGender(String gender) {
		this.gender = gender;
	}


	public int getSalary() {
		return salary;
	}


	public void setSalary(int salary) {
		this.salary = salary;
	}


//	to string method
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", gender=" + gender + ", salary=" + salary + "]";
	}


	



}
