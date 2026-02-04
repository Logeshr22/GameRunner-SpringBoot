package com.spring_project.game_runner_springboot;

import com.spring_project.game_runner_springboot.game.GameRunner;
import com.spring_project.game_runner_springboot.game.MarioGame;
import com.spring_project.game_runner_springboot.game.PacManGame;
import com.spring_project.game_runner_springboot.game.SuperContraGame;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GameRunnerSpringBootApplication {

	public static void main(String[] args) {
		var marioGame = new MarioGame();
		var superContraGame = new SuperContraGame();
		var pacManGame = new PacManGame();
		var gameRunner  = new GameRunner(marioGame);
		gameRunner.run();
//        SpringApplication.run(GameRunnerSpringBootApplication.class, args);
	}

}
