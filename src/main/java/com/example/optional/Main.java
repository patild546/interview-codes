
package com.example.optional;

import java.util.Optional;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Optional <String> name = Optional.of("Darshan");
		System.out.println(name.get());
		
		Optional <String> name1 = Optional.ofNullable("Darshan Patil");
		System.out.println(name1.get());
		
		Optional <String> name2 = Optional.empty();
        if(name2.isEmpty()) {
    		System.out.println("True it's Empty");
        }else {
        	// If have some data
        }
        
		Optional <String> name3 = Optional.ofNullable(null);
        if(name3.isPresent()) {
    		System.out.println(name3.get());
        }else {
    		System.out.println("Data is absent");
        }
        
		Optional <String> name4 = Optional.ofNullable("Javac");
        name4.ifPresent(value -> System.out.println(value));

		Optional <String> name5 = Optional.ofNullable("Javac");
        String str1 = name5.orElse("Nai he");
		System.out.println(str1);

		Optional <String> name6 = Optional.ofNullable(null);
        String str2 = name6.orElseGet(() -> "Nai he he");
		System.out.println(str2);
		
		Optional <String> name7 = Optional.ofNullable(null);
		try {
	        String str3 = name7.orElseThrow(() -> new RuntimeException("Not Found"));
			System.out.println(str3);
		}catch(Exception e) {
			System.out.println(e);
		}
		






	}

}
