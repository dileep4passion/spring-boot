package com.springlearn.buildin_spring_basics.examples.xml;

import java.util.Arrays;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.springlearn.buildin_spring_basics.game.GameRunner;


//
//@Configuration
//@ComponentScan
public class XmlConfigurationLauncher {

	public static void main(String[] args) {

		try (var context = 
				new ClassPathXmlApplicationContext("contextConfiguration.xml")) {
			
			Arrays.stream(context.getBeanDefinitionNames())
				.forEach(System.out::println);
			
			System.out.println(context.getBean("name"));
			
			System.out.println(context.getBean("age"));
			
			context.getBean(GameRunner.class).run();

		}
	}
	}


