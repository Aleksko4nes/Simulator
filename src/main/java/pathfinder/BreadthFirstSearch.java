package pathfinder;

import entities.Entity;
import entities.Food;
import entities.Obstacle;
import world.Coordinate;
import world.WorldMap;

import java.util.*;

public class BreadthFirstSearch implements PathFinder {

    private final WorldMap map;

    public BreadthFirstSearch(WorldMap worldMap) {
        this.map = worldMap;
    }


    @Override
    public List<Coordinate> getPathToFood(Coordinate start, Class<? extends Food> food) {

        List<Coordinate> path = new ArrayList<>();

        if (start == null) return path;

        Queue<Coordinate> queue = new LinkedList<>();
        Set<Coordinate> visited = new HashSet<>();
        Map<Coordinate, Coordinate> parent = new HashMap<>();

        queue.add(start);
        visited.add(start);
        parent.put(start, null);

        Coordinate foodCoordinate = null;

        while (!queue.isEmpty()) {
            Coordinate current = queue.poll();
            Entity inCellEntity = map.getEntity(current);

            if (food.isInstance(inCellEntity)) {
                foodCoordinate = current;
                break;
            }

            List<Coordinate> neighbors = current.getNeighbors();
            for (Coordinate neighbor : neighbors) {

                if (!visited.contains(neighbor) && map.isValidCoordinate(neighbor)) {
                    Entity neighborEntity = map.getEntity(neighbor);

                    if (neighborEntity instanceof Obstacle) {
                        visited.add(neighbor); // Помечаем как посещенную, но не добавляем в очередь
                        continue;
                    }

                    queue.add(neighbor);
                    visited.add(neighbor);
                    parent.put(neighbor, current);
                }
            }
        }

        if (foodCoordinate == null) {
            return path;
        }

        Coordinate current = foodCoordinate;
        while (current != null) {
            path.addFirst(current);
            current = parent.get(current);
        }
        return path;
    }

    @Override
    public Coordinate getNeighborCoordinateWithFood(Coordinate current, Class<? extends Food> food) {
        List<Coordinate> neighbors = current.getNeighbors();
        for (Coordinate neighbor : neighbors) {
            if (map.isValidCoordinate(neighbor)) {
                Entity entity = map.getEntity(neighbor);
                if (food.isInstance(entity)) {return neighbor;}
            }
        }
        return current;
    }
}
