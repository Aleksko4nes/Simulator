package actions.strategy;

import entities.Creature;
import entities.statics.Grass;
import pathfinder.BreadthFirstSearch;
import pathfinder.PathFinder;
import world.Coordinate;
import world.WorldMap;

import java.util.List;
import java.util.Random;

public class HerbivoreMoveStrategy implements MoveStrategy {

    @Override
    public void makeMove(WorldMap worldMap, Coordinate current) {

        PathFinder pathFinder = new BreadthFirstSearch(worldMap);
        Coordinate neighborFoodCoordinate = pathFinder.getNeighborCoordinateWithFood(current, Grass.class);
        List<Coordinate> pathToFood = pathFinder.getPathToFood(current, Grass.class);

        if (neighborFoodCoordinate != null && neighborFoodCoordinate != current) {
            eatFood(worldMap, neighborFoodCoordinate, current);
        } else if (pathToFood != null){
            makeMoveToFood(worldMap, pathToFood, current);
        }
       // makeRandomMove(worldMap, current);
    }

    private void makeMoveToFood(WorldMap map, List<Coordinate> moveTo, Coordinate coordinate) {
        Creature entity = (Creature) map.getEntity(coordinate);
        map.deleteEntity(coordinate);
        Coordinate newCoordinate = moveTo.get(entity.getSpeed());
        map.setEntity(newCoordinate, entity);
        entity.setCoordinate(newCoordinate);
    }

    private void eatFood(WorldMap map, Coordinate foodCoordinate, Coordinate current) {
        Creature entity = (Creature) map.getEntity(current);
        map.deleteEntity(current);
        map.setEntity(foodCoordinate, entity);
        entity.setHealthPoint(entity.getHealthPoint() + Grass.getHealingValue());
        entity.setCoordinate(foodCoordinate);
    }

    private void makeRandomMove(WorldMap map, Coordinate current) {
        Random random = new Random();
        Creature entity = (Creature) map.getEntity(current);
        List<Coordinate> possibleMoves = current.getNeighbors();
        Coordinate newCoordinate = possibleMoves.get(random.nextInt(possibleMoves.size()));
        map.deleteEntity(current);
        entity.setCoordinate(newCoordinate);
        map.setEntity(newCoordinate, entity);

    }
}
