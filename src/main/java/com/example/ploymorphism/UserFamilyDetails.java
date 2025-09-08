package com.example.ploymorphism;

public class UserFamilyDetails extends Age {

	public void showFamilyName() {
		System.out.println("Patil");

	}

	public void showFamilyName(int a) {
		System.out.println("Patil Kunbi - " + a);

	}

	public String showFamilyName(String name) {
		return name;

	}

	@Override
	public void showAge() {
		System.out.println("500");
	}

}
