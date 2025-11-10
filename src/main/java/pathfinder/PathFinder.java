package pathfinder;

import world.Coordinate;
import world.WorldMap;

public interface PathFinder {
    Coordinate getCoordinateForNextMoveToFood(WorldMap map, Coordinate start);
}
