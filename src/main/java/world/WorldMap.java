package world;

import entities.Entity;
import entities.MovableEntity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WorldMap {
    private final int height;
    private final int wight;
    private final Map<Coordinate, Entity> cells = new HashMap<>();

    public WorldMap(int height, int wight) {
        this.height = height;
        this.wight = wight;
    }

    public List<MovableEntity> getMovableEntities() {
        List<MovableEntity> entities = new ArrayList<>();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < wight; x++) {
                Entity entity = cells.get(new Coordinate(x, y));
                if (entity instanceof MovableEntity) {
                    entities.add((MovableEntity) entity);
                }
            }
        }
        return entities;
    }

    public boolean isValidCoordinate(Coordinate coordinate) {
        return coordinate.x() < wight && coordinate.y() < height;
    }

    public void deleteEntity(Coordinate coordinate) {
        cells.replace(coordinate, null);
    }

    public void setEntity (Coordinate coordinate, Entity entity) {
        cells.put(coordinate, entity);
    }

    public Entity getEntity (Coordinate coordinate) {
        return cells.get(coordinate);
    }

    public int getHeight() {
        return height;
    }

    public int getWight() {
        return wight;
    }

}
