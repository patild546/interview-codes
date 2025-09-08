package com.example.string.tricky;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Darshan" + null);

		System.out.println(null + "Darshan");

		// Compile Time
		// System.out.println(null);

		System.out.println(25 + "Darshan");

		System.out.println(2500 + 25 + "Darshan");

		System.out.println("Darshan" + 10 + 10);

		System.out.println("Darshan : " + true);

		System.out.println("Darshan" + 'A');

		System.out.println('A' + 'B');

		System.out.println("Darshan" + 'A' + 'B');

	}

}
