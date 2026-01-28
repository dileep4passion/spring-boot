package com.springlearn.buildin_spring_basics;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.springlearn.buildin_spring_basics.game.GameRunner;
import com.springlearn.buildin_spring_basics.game.GamingConsole;

public class GamingSpringApp03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try (var context = 
				new AnnotationConfigApplicationContext
					(GamingConfiguration.class)) {

			context.getBean(GamingConsole.class).up();
			
			context.getBean(GameRunner.class).run();

		}
	}

}
