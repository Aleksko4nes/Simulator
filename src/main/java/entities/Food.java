package entities;

import world.Coordinate;
import world.WorldMap;

public interface Food {
    default void die(WorldMap map, Coordinate current) {
        if (!(map.getEntity(current) == null)) {
            map.setEntity(current, null);
        }
    }
}
