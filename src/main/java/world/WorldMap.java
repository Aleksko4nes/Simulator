package world;

import entities.Entity;

import java.util.HashMap;
import java.util.Map;

public class WorldMap {
    private int height;
    private int wight;
    private Map<Coordinate, Entity> cells = new HashMap<>();

    public WorldMap(int height, int wight) {
        this.height = height;
        this.wight = wight;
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
