package entity;

import world.WorldMap;

public class Predator extends Creature {
    private int attackPower;

    public Predator(int x, int y, int speed, int hp, int attackPower) {
        super(x, y, speed, hp);
        this.attackPower = attackPower;
    }

    @Override
    public void makeMove(WorldMap worldMap) {

    }
}
