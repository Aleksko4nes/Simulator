package actions.strategy;

import config.Config;
import entities.dynamics.Herbivore;
import pathfinder.BreadthFirstSearch;
import pathfinder.PathFinder;
import world.Coordinate;
import world.WorldMap;
import java.util.ArrayList;
import java.util.List;


public class PredatorMoveStrategy implements MoveStrategy {

    @Override
    public Coordinate getMove(WorldMap worldMap, Coordinate coordinate) {

        PathFinder pathFinder = new BreadthFirstSearch(worldMap);
        List<Coordinate> pathToFood = pathFinder.getPathToFood(coordinate, Herbivore.class);
        Coordinate neighborFoodCoordinate = pathFinder.getNeighborCoordinateWithFood(coordinate, Herbivore.class);

        if (neighborFoodCoordinate != null && neighborFoodCoordinate != coordinate) {
            return neighborFoodCoordinate;
        } else if (pathToFood != null) {
            return getMoveToFood(worldMap, pathToFood, coordinate);
        } else return getRandomMove(worldMap, coordinate);
    }

    private Coordinate getMoveToFood(WorldMap map, List<Coordinate> moveTo, Coordinate coordinate) {
        if (moveTo.size() <= 2) {
            return moveTo.getFirst();
        } else {
            Coordinate newCoordinate = moveTo.get(Config.PREDATOR_SPEED_VALUE);
            if (isValidMove(newCoordinate, map)) {
                return newCoordinate;
            }
        }
        return coordinate;
    }

    private Coordinate getRandomMove(WorldMap map, Coordinate current) {
        List<Coordinate> possibleMoves = current.getNeighbors();
        List<Coordinate> validPossibleMoves = new ArrayList<>();
        for (Coordinate coordinate : possibleMoves) {
            if (map.isValidCoordinate(coordinate)) {
                validPossibleMoves.add(coordinate);
            }
        }
        for (Coordinate newCord : validPossibleMoves) {
            if (isValidMove(newCord, map)) {
                return newCord;
            }
        }
        return current;
    }

    private boolean isValidMove(Coordinate newCoordinate, WorldMap map) {
        if (map.isValidCoordinate(newCoordinate)) {
            return map.getEntity(newCoordinate) == null;
        }
        return false;
    }
}
