package com.example.inheritance;

public interface School {

	default void ShowSchoolName() {
		System.out.println("City International - Kothrud");
	}

}
