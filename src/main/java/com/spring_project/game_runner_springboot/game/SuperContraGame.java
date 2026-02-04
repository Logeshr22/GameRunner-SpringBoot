package com.spring_project.game_runner_springboot.game;

public class SuperContraGame implements Game {
    public void up(){
        System.out.println("Up");
    }

    public void down(){
        System.out.println("Sit Down");
    }

    public void left(){
        System.out.println("Go Back");
    }

    public void right(){
        System.out.println("Shoot a bullet");
    }

}
