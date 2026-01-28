package com.springlearn.buildin_spring_basics.examples.business;

import java.util.Arrays;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;



@Configuration
@ComponentScan
public class RealworldExample {

	public static void main(String[] args) {
		try (var context = new AnnotationConfigApplicationContext(RealworldExample.class)) {
			
			Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);
			
			System.out.println(context.getBean(BusinessCalculationService.class).findMax() );
		}
	}

}


