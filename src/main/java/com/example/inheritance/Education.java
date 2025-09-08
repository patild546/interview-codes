package com.example.inheritance;

public class Education implements School, College {

	@Override
	public void showCollegeName() {
		System.out.println("City International College - Kothrud");
	}

}
