package entities.dynamics;

import actions.strategy.MoveStrategy;
import actions.strategy.PredatorMoveStrategy;
import entities.Creature;
import entities.Food;
import entities.MovableEntity;
import world.Coordinate;
import world.WorldMap;

public class Predator extends Creature implements MovableEntity {
    private final MoveStrategy strategy = new PredatorMoveStrategy();
    private final int attackValue;

    public Predator() {
        this.healthPoint = 10;
        this.speed = 1;
        this.attackValue = 7;
        this.coordinate = null;
    }

    @Override
    public void makeMove(WorldMap map) {
        Coordinate newCoordinate = strategy.getMove(map, this.coordinate);
        if (canEat(map, newCoordinate)) {
            eatFoodOrAttack(map, newCoordinate);
        }
        map.deleteEntity(this.coordinate);
        map.setEntity(newCoordinate, this);
        this.coordinate = newCoordinate;
    }

    private void eatFoodOrAttack(WorldMap map, Coordinate foodCoordinate) {
        Food food = (Food) map.getEntity(foodCoordinate);
        if (food.getHealthPoint() > attackValue) {
            attack(food);
        } else {
            food.die(map);
        }
    }

    private void attack(Food food) {
        food.setHealthPoint(food.getHealthPoint() - attackValue);
    }

    private boolean canEat(WorldMap map, Coordinate coordinate) {
        return map.getEntity(coordinate) instanceof Herbivore;
    }

    @Override
    public String getIcon() {
        return "\uD83E\uDD81";
    }
}
