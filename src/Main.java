import simulation.Simulation;
import world.Position;
import entity.Entity;
import entity.Herbivore;
import world.WorldMap;
import java.util.ArrayList;
import java.util.Collection;
import entity.*;
import world.WorldMap;
import java.util.Collection;

import java.util.HashMap;
import entity.*;
import renderer.WorldRenderer;
import world.WorldMap;

public class Main {
    public static void main(String[] args) {
//        Simulation simulation = new Simulation();
//        simulation.start();
        Simulation simulation = new Simulation();

        simulation.start();

        simulation.nextTurn();
        simulation.nextTurn();
        simulation.nextTurn();
        simulation.nextTurn();

        System.out.println("Hello World");

        System.out.println("Изменения в ветке dev");

        System.out.println("hdwjj");
    }
}