package com.example.thread;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		User user = new User();
		user.start();
		
		UserDetails userD = new UserDetails();
		Thread t1 = new Thread(userD);
		t1.start();

	}

}
