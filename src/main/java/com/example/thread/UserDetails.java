package com.example.thread;

public class UserDetails implements Runnable{

	@Override
	public void run() {
		System.out.println("Thread implemented by implementing runnable interface");
	}

}
