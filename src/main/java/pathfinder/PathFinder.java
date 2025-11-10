package pathfinder;

import entities.Food;
import world.Coordinate;

import java.util.List;

public interface PathFinder {
    List<Coordinate> getPathToFood(Coordinate start, Class<? extends Food> food);
    Coordinate getNeighborCoordinateWithFood(Coordinate current, Class<? extends Food> food);

}
