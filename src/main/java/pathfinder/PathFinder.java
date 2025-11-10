package pathfinder;

import entities.Food;
import world.Coordinate;
import world.WorldMap;

public interface PathFinder {
    Coordinate getCoordinateForNextMoveToFood(WorldMap map, Coordinate start);
    boolean isFoodNear(WorldMap map, Coordinate current, Class<? extends Food> food);
}
