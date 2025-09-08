package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.abstraction.OwnerDetails;
import com.example.encapsulation.User;
import com.example.inheritance.Education;
import com.example.inheritance.User01;
import com.example.inheritance.User02;
import com.example.inheritance.UserDepartments;
import com.example.inheritance.UserDetails;
import com.example.ploymorphism.UserFamilyDetails;

@SpringBootApplication
public class InterviewCodesApplication {

	public static void main(String[] args) {
		SpringApplication.run(InterviewCodesApplication.class, args);

		// Single Inheritance
		UserDepartments userDepartments = new UserDepartments();
		userDepartments.showUserName();
		userDepartments.showUserDepartments();
		
		// MultiLevel Inheritance
		UserDetails userDetails = new UserDetails();
		userDetails.showUserDepartments();
		userDetails.showUserName();
		userDetails.showUserSalary();
		
		// Hierarchical Inheritance
		User01 user01 = new User01();
		user01.showUserName();
		User02 user02 = new User02();
		user02.showUserName();
		
		// Multiple Inheritance
		Education education = new Education();
		education.showCollegeName();
		education.ShowSchoolName();
		
		// Encapsulation
		User user = new User();
        user.setSalary(100);
        System.out.println(user.getSalary());
        
        // Abstraction 
        OwnerDetails ownerDetails = new OwnerDetails();
        ownerDetails.showEmployees();
        ownerDetails.showGadaElectronicsOwnerName();
        ownerDetails.showRevenue();
        
        // Polymorphism
        // Function OverLoading -
        UserFamilyDetails userFamilyDetails = new UserFamilyDetails();
        userFamilyDetails.showFamilyName();
        userFamilyDetails.showFamilyName(10);
        String str = userFamilyDetails.showFamilyName("Patil </>");
		System.out.println(str);
        // Function OverRide -
		userFamilyDetails.showAge();

	}

}
