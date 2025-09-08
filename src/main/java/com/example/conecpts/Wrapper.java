package com.example.conecpts;

import org.springframework.boot.SpringApplication;

import com.example.InterviewCodesApplication;

public class Wrapper {

	public static void main(String[] args) {
		SpringApplication.run(InterviewCodesApplication.class, args);

		int a = 50;
		Integer a1 = a;
		System.out.println(a1);

		Float f = 20.20f;
		float f1 = f;
		System.out.println(f1);

		// ParseInt an ValueOf method.
		String str = "100";
		int i1 = Integer.parseInt(str);
		System.out.println(i1);

		String str1 = "100.10";
        Float f2 = Float.valueOf(str1);
		System.out.println(f2);

	}

}
