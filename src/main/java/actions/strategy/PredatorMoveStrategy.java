package actions.strategy;

import entities.Creature;
import entities.Entity;
import entities.Food;
import entities.dynamics.Herbivore;
import entities.dynamics.Predator;
import entities.statics.Grass;
import pathfinder.BreadthFirstSearch;
import pathfinder.PathFinder;
import world.Coordinate;
import world.WorldMap;

import java.util.List;
import java.util.Random;

public class PredatorMoveStrategy implements MoveStrategy{

    @Override
    public void makeMove(WorldMap worldMap, Coordinate coordinate) {

        PathFinder pathFinder = new BreadthFirstSearch(worldMap);
        List<Coordinate> pathToFood = pathFinder.getPathToFood(coordinate, Herbivore.class);
        Coordinate neighborFoodCoordinate = pathFinder.getNeighborCoordinateWithFood(coordinate, Herbivore.class);

        if (neighborFoodCoordinate != null && neighborFoodCoordinate != coordinate) {
            if (canEat(worldMap, neighborFoodCoordinate, coordinate)) {
                eatFood(worldMap, neighborFoodCoordinate, coordinate);
            }
            attack(worldMap, neighborFoodCoordinate, coordinate);
        } else if (pathToFood != null){
            makeMoveToFood(worldMap, pathToFood, coordinate);
        }
       // makeRandomMove(worldMap, coordinate);
    }

    private void makeMoveToFood(WorldMap map, List<Coordinate> moveTo, Coordinate coordinate) {
        Creature entity = (Creature) map.getEntity(coordinate);
        map.deleteEntity(coordinate);
        Coordinate newCoordinate = moveTo.get(entity.getSpeed());
        map.setEntity(newCoordinate, entity);
        entity.setCoordinate(newCoordinate);
    }

    private void eatFood(WorldMap map, Coordinate foodCoordinate, Coordinate current) {
        Entity entity = map.getEntity(current);
        map.deleteEntity(current);
        map.setEntity(foodCoordinate, entity);
        entity.setCoordinate(foodCoordinate);
    }

    private void makeRandomMove(WorldMap map, Coordinate current) {
        Random random = new Random();
        Entity entity = map.getEntity(current);
        List<Coordinate> possibleMoves = current.getNeighbors();
        Coordinate newCoordinate = possibleMoves.get(random.nextInt(possibleMoves.size()));
        map.deleteEntity(current);
        entity.setCoordinate(newCoordinate);
        map.setEntity(newCoordinate, entity);

    }

    private void attack(WorldMap map, Coordinate foodCoordinate, Coordinate coordinate) {
        Predator predator = (Predator) map.getEntity(coordinate);
        Herbivore herbivore = (Herbivore) map.getEntity(foodCoordinate);
        herbivore.setHealthPoint(herbivore.getHealthPoint() - predator.getAttackValue());
    }

    private boolean canEat(WorldMap map, Coordinate foodCoordinate, Coordinate coordinate) {
        if (!(map.getEntity(foodCoordinate) instanceof Herbivore)) return false;

        Predator predator = (Predator) map.getEntity(coordinate);
        Creature herbivore = (Herbivore) map.getEntity(foodCoordinate);
            if (herbivore.getHealthPoint() < predator.getAttackValue() ) {
                return true;
            }
            return false;
    }
}
