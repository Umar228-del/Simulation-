package renderer;
import entity.*;
import world.WorldMap;

public class WorldRenderer {
    public void render(WorldMap worldMap) {

        for (int y = 0; y < worldMap.getHeight(); y++) {

            for (int x = 0; x < worldMap.getWidth(); x++) {

                Entity entity = worldMap.getEntity(x, y);

                if (entity == null) {
                    System.out.print("⬜ ");
                } else if (entity instanceof Herbivore) {
                    System.out.print("🐇 ");
                } else if (entity instanceof Predator) {
                    System.out.print("🐺 ");
                } else if (entity instanceof Grass) {
                    System.out.print("🌿 ");
                } else if (entity instanceof Rock) {
                    System.out.print("🪨 ");
                } else if (entity instanceof Tree) {
                    System.out.print("🌳 ");
                }

            }
            System.out.println();

        }
    }

}
