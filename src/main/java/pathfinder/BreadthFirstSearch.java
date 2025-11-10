package pathfinder;

import entities.Entity;
import entities.Food;
import world.Coordinate;
import world.WorldMap;

import java.util.*;

public class BreadthFirstSearch implements PathFinder {

    @Override
    public Coordinate getCoordinateForNextMoveToFood(WorldMap map, Coordinate start) {

        if (start == null) return null;

        Queue<Coordinate> queue = new LinkedList<>();
        Set<Coordinate> visited = new HashSet<>();
        Map<Coordinate, Coordinate> parent = new HashMap<>();

        queue.add(start);
        visited.add(start);
        parent.put(start, null);

        while (!queue.isEmpty()) {
            Coordinate current = queue.poll();
            Entity inCellEntity = map.getEntity(current);

            if (inCellEntity instanceof Food) {
                Coordinate step = current;
                while (parent.get(current) != null && parent.get(step) != start){
                    step = parent.get(step);
                }
                return parent.get(step) == start ? step : null;
            }

            List<Coordinate> neighbors = current.getNeighbors();
            for (Coordinate neighbor : neighbors) {
                if (visited.contains(neighbor) && map.isValidMove(current)) {
                    queue.add(neighbor);
                    visited.add(neighbor);
                    parent.put(neighbor, current);
                }
            }
        }
        return null;
    }

    public boolean isFoodNear(WorldMap map, Coordinate current, Class<? extends Food> food) {
        List<Coordinate> neighbors = current.getNeighbors();

        for (Coordinate neighbor : neighbors) {
                Entity entity = map.getEntity(neighbor);
                if (food.isInstance(entity)) {
                    return true;
            }
        }
        return false;
    }
}
