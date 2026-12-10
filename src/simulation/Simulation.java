package simulation;

import entity.*;
import renderer.WorldRenderer;
import world.WorldMap;

public class Simulation {
    private WorldMap worldMap;
    private WorldRenderer renderer;
    private int currentTurn = 0;

    public Simulation() {
        this.worldMap = new WorldMap(10, 10);
        this.renderer = new WorldRenderer();

    }

    public void setup() {
        worldMap.addEntity(new Herbivore(2,3,1,10));
        worldMap.addEntity(new Herbivore(5,2,1,10));
        worldMap.addEntity(new Predator(7,5,2,15,5));
        worldMap.addEntity(new Grass(4,1));
        worldMap.addEntity(new Grass(6,8));
        worldMap.addEntity(new Rock(1,2));
        worldMap.addEntity(new Tree(8,7));

    }

    public void start() {
        setup();
        nextTurn();
    }

    public void nextTurn() {
        currentTurn++;
        System.out.println("Ход: " + currentTurn);

        for (Entity entity : worldMap.getEntities()) {
            if (entity instanceof Creature) {
                Creature creature = (Creature) entity;
                creature.makeMove(worldMap);
            }
        }
        renderer.render(worldMap);

    }
}
