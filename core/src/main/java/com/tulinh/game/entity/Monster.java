package com.tulinh.game.entity;

public class Monster {

    private String name;
    private int level;
    private float x;
    private float y;
    private int expDrop;

    public Monster(String name, int level, int expDrop) {
        this.name = name;
        this.level = level;
        this.expDrop = expDrop;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public int getExpDrop() {
        return expDrop;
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
