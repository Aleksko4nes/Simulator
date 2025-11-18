package entities.dynamics;

import actions.strategy.HerbivoreMoveStrategy;
import actions.strategy.MoveStrategy;
import entities.Creature;
import entities.Food;
import entities.MovableEntity;
import entities.statics.Grass;
import world.Coordinate;
import world.WorldMap;

import java.util.List;
import java.util.Random;


public class Herbivore extends Creature implements Food, MovableEntity {
    private final MoveStrategy moveStrategy = new HerbivoreMoveStrategy();

    public Herbivore() {
        this.speed = 1;
        this.healthPoint = 10;
    }

    @Override
    public void makeMove(WorldMap map) {
        moveStrategy.makeMove(map, this.coordinate);
    }

    @Override
    public void die(WorldMap map) {
        map.deleteEntity(this.getCoordinate());
    }

    @Override
    public String getIcon() {
        return "\uD83E\uDD93";
    }
}
