package com.tulinh.game.entity;

public class Player {

    private String name;
    private int level;
    private float x;
    private float y;

    public Player(String name) {
        this.name = name;
        this.level = 1;
        this.x = 0;
        this.y = 0;
    }

    // Tạm thời chỉ cần getter/setter cơ bản
    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public void setPosition(float x, float y) {
        this.x = x;
        this.y = y;
    }
}

