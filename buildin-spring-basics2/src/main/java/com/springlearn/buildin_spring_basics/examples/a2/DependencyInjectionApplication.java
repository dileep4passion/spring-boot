package com.springlearn.buildin_spring_basics.examples.a2;

import java.util.Arrays;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;



@Configuration
@ComponentScan
public class DependencyInjectionApplication {

	public static void main(String[] args) {
		try (var context = new AnnotationConfigApplicationContext(DependencyInjectionApplication.class)) {
			
			Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);
		}
	}

}


