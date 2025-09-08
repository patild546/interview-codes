package com.example.abstraction;

public class OwnerDetails extends GadaElectronics implements Employees {

	@Override
	public void showEmployees() {
		System.out.println("Mr. Darshan Patil");

	}

	@Override
	public void showGadaElectronicsOwnerName() {
		System.out.println("Mr. Darshan Patil");

	}

	@Override
	public void showRevenue() {
		System.out.println("$50000000");

	}

}
