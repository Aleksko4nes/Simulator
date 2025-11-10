package entities.dynamics;

import entities.Creature;
import entities.Food;
import entities.MovableEntity;
import entities.statics.Grass;
import pathfinder.BreadthFirstSearch;
import pathfinder.PathFinder;
import world.Coordinate;
import world.WorldMap;

public class Herbivore extends Creature implements Food, MovableEntity {
    private final PathFinder pathFinder;

    public Herbivore() {
        this.healthValue = 10;
        this.speed = 2;
        pathFinder = new BreadthFirstSearch();
    }

    @Override
    public void makeMove(WorldMap map) {
        if (pathFinder.isFoodNear(map, this.getCoordinate(), Grass.class)) {
            eat(map);
        }
    }

    private void eat(WorldMap map) {
        Grass grass = new Grass();
        setHealthValue(healthValue + grass.getHealingValue());
        grass.die(map, grass.getCoordinate());
        map.setEntity(this.getCoordinate(), null);
        map.setEntity(grass.getCoordinate(), this);
    }


    @Override
    public Coordinate getCoordinate() {
        return this.coordinate;
    }

    @Override
    public void setCoordinate(Coordinate coordinate) {
        this.coordinate = coordinate;
    }

    public int getHealthValue() {
        return healthValue;
    }

    public void setHealthValue(int healthValue) {
        this.healthValue = healthValue;
    }

    @Override
    public String getIcon() {
        return "\uD83E\uDD93";
    }

}
