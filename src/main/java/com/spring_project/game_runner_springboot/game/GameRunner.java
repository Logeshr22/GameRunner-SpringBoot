package com.spring_project.game_runner_springboot.game;

public class GameRunner {
    private final Game game;
    public GameRunner(Game game) {
        this.game = game;
    }

    public void run() {
        System.out.println("Running Game - " + game);
        game.up();
        game.down();
        game.left();
        game.right();
    }
}
