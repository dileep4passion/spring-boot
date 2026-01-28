package com.springlearn.buildin_spring_basics;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.springlearn.buildin_spring_basics.game.GameRunner;
import com.springlearn.buildin_spring_basics.game.GamingConsole;
import com.springlearn.buildin_spring_basics.game.PacmanGame;

@Configuration
public class GamingConfiguration {

	@Bean
	public GamingConsole game() {
		var game = new PacmanGame();
		return game;
	}

	@Bean
	public GameRunner gameRunner(GamingConsole game) {
		var gameRunner = new GameRunner(game);
		return gameRunner;
	}

}
