package world;

import entity.Entity;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.Collection;

public class WorldMap {

    private final Map<Position, Entity> entities = new HashMap<>();

    private final int width;
    private final int height;

    public WorldMap(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public boolean isInside(int x, int y) {
        return x >= 0 && x < width &&
                y >= 0 && y < height;
    }

    public void addEntity(Entity entity) {
        int x = entity.getX();
        int y = entity.getY();

        if (!isInside(x, y)) {
            throw new IllegalArgumentException("Координаты за пределами карты");
        }

        Position position = new Position(x, y);

        if (entities.containsKey(position)) {
            throw new IllegalArgumentException("Клетка уже занята");
        }

        entities.put(position, entity);
    }

    public Entity getEntity(int x, int y) {

        if (!isInside(x, y)) {
            throw new IllegalArgumentException("Координаты за пределами карты");
        }

        Position position = new Position(x, y);

        return entities.get(position);
    }

    public void removeEntity(int x, int y) {

        if (!isInside(x, y)) {
            throw new IllegalArgumentException("Координаты за пределами карты");
        }

        Position position = new Position(x, y);

        entities.remove(position);
    }

    public Collection<Entity> getEntities() {
        return new ArrayList<>(entities.values());
    }

    public void moveEntity(Entity entity, int newX, int newY) {
        if (!isInside(newX, newY)) {
            throw new IllegalArgumentException("Новые координаты за пределами карты");
        }

        Position newPosition = new Position(newX, newY);

        if (entity.getX() == newX && entity.getY() == newY) {
            return;
        }

        if (entities.containsKey(newPosition)) {
            throw new IllegalArgumentException("Новая клетка уже занята");
        }

        Position oldPosition = new Position(entity.getX(), entity.getY());

        if (entities.get(oldPosition) != entity) {
            throw new IllegalArgumentException("Объект не найден на карте");
        }
        entities.remove(oldPosition);

        entity.setPosition(newX, newY);

        entities.put(newPosition, entity);

    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
