package com.example.encapsulation;

public class User {

	private int salary = 500;

	public int getSalary() {
		return salary + 100;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

}

