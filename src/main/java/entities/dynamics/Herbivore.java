package entities.dynamics;

import actions.move_strategy.HerbivoreMoveStrategy;
import actions.move_strategy.MoveStrategy;
import entities.Creature;
import entities.Food;
import entities.MovableEntity;
import entities.statics.Grass;
import world.Coordinate;
import world.WorldMap;

public class Herbivore extends Creature implements Food, MovableEntity {
    private MoveStrategy moveStrategy;
    private int healthValue;

    public Herbivore() {
        this.healthValue = 10;
        this.coordinate = null;
        this.moveStrategy = new HerbivoreMoveStrategy();
    }

    @Override
    public void die(WorldMap map) {
        if (!(map.getEntity(this.coordinate) == null)) {
            map.setEntity(this.coordinate, null);
        }
    }

    @Override
    public void makeMove(WorldMap map) {
        moveStrategy.makeMove(map);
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

    private Food canEat() {
        return new Grass();
    }

}
