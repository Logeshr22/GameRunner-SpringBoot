package com.spring_project.game_runner_springboot.game;

public class MarioGame implements Game {
    public void up(){
        System.out.println("Jump");
    }

    public void down(){
        System.out.println("Go into the hole");
    }

    public void left(){
        System.out.println("Go Back");
    }

    public void right(){
        System.out.println("Accelerate");
    }
}
