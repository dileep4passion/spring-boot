package com.springlearn.buildin_spring_basics.springbasics;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

//Eliminate verbosity in creating Java Beans
//Public accessor methods, constructor, 
//equals, hashcode and toString are automatically created. 
//Released in JDK 16.

record Person (String name, int age, Address address) { };

//Address - firstLine & city
record Address(String firstLine, String city){ };

@Configuration
public class SpringConfiguration {
	
	@Bean
	public String name() {
		return "Sai";
	}
	
	@Bean
	public int age() {
		return 24;
	}
	
	@Bean
	public Person person() {
		return new Person("Dileep", 25, new Address("Main Street", "Utrecht"));		
	}

	@Bean
	public Person person2MethodCall() {
		return new Person(name(), age(), address()); //name, age		
	}

	@Bean
	public Person person3Parameters(String name, int age, Address address3) {
		//name,age,address2
		return new Person(name, age, address3); //name, age		
	}

//	@Bean
//	@Primary
//	//No qualifying bean of type 'com.in28minutes.learnspringframework.Address' 
//	//available: expected single matching bean but found 2: address2,address3
//	public Person person4Parameters(String name, int age, Address address) {
//		//name,age,address2
//		return new Person(name, age, address); //name, age		
//	}
//
//	@Bean
//	public Person person5Qualifier(String name, int age, @Qualifier("address3qualifier") Address address) {
//		//name,age,address2
//		return new Person(name, age, address); //name, age		
//	}

	
	@Bean(name = "address2")
//	@Primary
	public Address address() {
		return new Address("Baker Street", "London");		
	}

	@Bean(name = "address3")
//	@Qualifier("address3qualifier")
	public Address address3() {
		return new Address("Motinagar", "Hyderabad");		
	}

}