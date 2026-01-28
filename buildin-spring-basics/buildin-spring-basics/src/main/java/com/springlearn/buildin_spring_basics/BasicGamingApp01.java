package com.springlearn.buildin_spring_basics;

import com.springlearn.buildin_spring_basics.game.*;

public class BasicGamingApp01 {

	public static void main(String[] args) {
		var game = new MarioGame();
//		var game = new SuperContra();
//		var game = new PacmanGame()
		
		var gameRunner = new GameRunner(game);
		
		gameRunner.run();
	
		
		
	}

}
