package entity;
import java.util.Random;
import world.WorldMap;

public class Herbivore extends Creature {

    public Herbivore(int x, int y, int speed, int hp) {
        super(x, y, speed, hp);
    }

    @Override
    public void makeMove(WorldMap worldMap) {

        int x = getX();
        int y = getY();

        int minDistance = Integer.MAX_VALUE;
        int closestGrassX = -1;
        int closestGrassY = -1;

        for (Entity entity : worldMap.getEntities()) {
            if (entity instanceof Grass) {
                int grassX = entity.getX();
                int grassY = entity.getY();

                int distance = Math.abs(grassX - x) + Math.abs(grassY - y);
                if (distance < minDistance) {
                    minDistance = distance;

                    closestGrassX = grassX;
                    closestGrassY = grassY;
                }
            }
        }

        // Проверяем, нашли ли траву
        if (closestGrassX == -1) {
            return;
        }
        // Определяем новые координаты зайца
        int newX = x;
        int newY = y;

        if (closestGrassX > x) {
            newX = x + 1;
        } else if (closestGrassX < x) {
            newX = x - 1;
        } else if (closestGrassY < y) {
            newY = y - 1;
        } else if (closestGrassY > y) {
            newY = y + 1;
        }

        worldMap.moveEntity(this, newX, newY);

    }
}
