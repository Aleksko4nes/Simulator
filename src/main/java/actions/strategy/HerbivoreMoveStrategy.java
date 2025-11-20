package actions.strategy;

import config.Config;
import entities.Creature;
import entities.Food;
import entities.dynamics.Herbivore;
import entities.statics.Grass;
import pathfinder.BreadthFirstSearch;
import pathfinder.PathFinder;
import world.Coordinate;
import world.WorldMap;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class HerbivoreMoveStrategy implements MoveStrategy {

    @Override
    public Coordinate getMove(WorldMap worldMap, Coordinate current) {

        PathFinder pathFinder = new BreadthFirstSearch(worldMap);
        Coordinate neighborFoodCoordinate = pathFinder.getNeighborCoordinateWithFood(current, Grass.class);
        List<Coordinate> pathToFood = pathFinder.getPathToFood(current, Grass.class);

        if (neighborFoodCoordinate != null && neighborFoodCoordinate != current) {
            return neighborFoodCoordinate;

        } else if (pathToFood != null) {
            return getMoveToFood(worldMap, pathToFood, current);
        } else return getRandomMove(worldMap, current);
    }

    private Coordinate getMoveToFood(WorldMap map, List<Coordinate> moveTo, Coordinate coordinate) {

        if (moveTo.size() <= 2) {
            return moveTo.getFirst();
        } else {
            Coordinate newCoordinate = moveTo.get(Config.HERBIVORE_SPEED_VALUE);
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
