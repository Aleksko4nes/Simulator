package map;

import entities.Entity;

import java.util.HashMap;
import java.util.Map;

public class WorldMap {
    private final int width; //ширина
    private final int height; //высота
    Map<Coordinate, Entity> map = new HashMap<>();

    public WorldMap(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void setEntity(int x, int y, Entity entity) {
        map.put(new Coordinate(x,y), entity);
    }
    
}
