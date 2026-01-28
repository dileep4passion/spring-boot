package com.springlearn.buildin_spring_basics.game;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


@Configuration
@ComponentScan("com.springlearn.buildin_spring_basics.game")
public class GameAppLauncher {

	public static void main(String[] args) {
		try (var context = new AnnotationConfigApplicationContext(GameAppLauncher.class)) {

			context.getBean(GamingConsole.class).up();
			
			context.getBean(GameRunner.class).run();

		}
	}

}


