package entities.dynamics;

import entities.Creature;
import entities.Food;
import entities.MovableEntity;
import world.Coordinate;
import world.WorldMap;

public class Predator extends Creature implements MovableEntity {

    @Override
    public void makeMove(WorldMap map) {

    }

    @Override
    public Coordinate getCoordinate() {
        return this.coordinate;
    }

    @Override
    public void setCoordinate(Coordinate coordinate) {
        this.coordinate = coordinate;
    }

    @Override
    public String getIcon() {
        return "\uD83E\uDD81";
    }
}
