package entities.dynamics;

import actions.strategy.HerbivoreMoveStrategy;
import actions.strategy.MoveStrategy;
import config.Config;
import entities.Creature;
import entities.Food;
import entities.MovableEntity;
import entities.statics.Grass;
import world.Coordinate;
import world.WorldMap;

public class Herbivore extends Creature implements Food, MovableEntity {
    private final MoveStrategy moveStrategy = new HerbivoreMoveStrategy();

    public Herbivore() {
        this.healthPoint = Config.HERBIVORE_HEALTH_VALUE;
        this.speed = Config.HERBIVORE_SPEED_VALUE;
        this.coordinate = null;
    }

    @Override
    public void makeMove(WorldMap map) {
        if (!this.isAlive()) {
            die(map);
        }
        Coordinate newCoordinate = moveStrategy.getMove(map, this.coordinate);

        if (canEat(map, newCoordinate)) {
            eatFood(map, newCoordinate);
        }
        map.deleteEntity(this.coordinate);
        map.setEntity(newCoordinate, this);
        this.coordinate = newCoordinate;
    }

    private boolean canEat(WorldMap map, Coordinate coordinate) {
        return map.getEntity(coordinate) instanceof Grass;
    }

    private void eatFood(WorldMap map, Coordinate coordinate) {
        map.deleteEntity(coordinate);
        heal();
    }

    private void heal() {
        this.healthPoint += Config.GRASS_HEALING_VALUE;
    }

    @Override
    public void die(WorldMap map) {
        map.deleteEntity(this.getCoordinate());
    }

    @Override
    public String getIcon() {
        return "\uD83E\uDD93";
    }

    private boolean isAlive() {
        return getHealthPoint() > 0;
    }
}
