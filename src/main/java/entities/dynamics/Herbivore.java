package entities.dynamics;

import entities.Creature;
import entities.Food;
import entities.MovableEntity;
import entities.statics.Grass;
import pathfinder.BreadthFirstSearch;
import pathfinder.PathFinder;
import world.Coordinate;
import world.WorldMap;

import java.util.List;
import java.util.Random;


public class Herbivore extends Creature implements Food, MovableEntity {

    public Herbivore() {
        this.speed = 1;
        this.healthPoint = 10;
    }

    @Override
    public void makeMove(WorldMap map) {

        if (this.coordinate == null) {
            System.out.println("Ошибка: координаты Herbivore не установлены");
            return;
        }
        PathFinder pathFinder = new BreadthFirstSearch(map);
        Coordinate neighborFoodCoordinate = pathFinder.getNeighborCoordinateWithFood(this.getCoordinate(), Grass.class);
        List<Coordinate> pathToFood = pathFinder.getPathToFood(this.getCoordinate(), Grass.class);

        if (neighborFoodCoordinate != null && neighborFoodCoordinate != this.getCoordinate()) {
            eatFood(map, neighborFoodCoordinate);
        } else if (pathToFood != null){
            makeMoveToFood(map, pathToFood);
        } else {
            makeRandomMove(map);
        }
        System.out.println(this.getCoordinate());
    }


    @Override
    public void die(WorldMap map) {
        map.deleteEntity(this.getCoordinate());
    }

    @Override
    public String getIcon() {
        return "\uD83E\uDD93";
    }

    private void makeMoveToFood(WorldMap map, List<Coordinate> moveTo) {
        map.deleteEntity(this.getCoordinate());
        Coordinate newCoordinate = moveTo.get(speed);
        map.setEntity(newCoordinate, this);
        this.coordinate = newCoordinate;
    }

    private void eatFood(WorldMap map, Coordinate foodCoordinate) {
        map.deleteEntity(this.getCoordinate());
        map.setEntity(foodCoordinate, this);
        this.healthPoint += Grass.getHealingValue();
        this.coordinate = foodCoordinate;
    }

    private void makeRandomMove(WorldMap map) {
        Random random = new Random();
        List<Coordinate> possibleMoves = this.coordinate.getNeighbors();
        Coordinate newCoordinate = possibleMoves.get(random.nextInt(possibleMoves.size()));
        map.deleteEntity(this.getCoordinate());
        map.setEntity(newCoordinate, this);
        this.coordinate = newCoordinate;
    }


}
