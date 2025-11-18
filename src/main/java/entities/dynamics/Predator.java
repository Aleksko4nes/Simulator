package entities.dynamics;

import actions.strategy.MoveStrategy;
import actions.strategy.PredatorMoveStrategy;
import entities.Creature;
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
    }

    @Override
    public void makeMove(WorldMap map) {
    strategy.makeMove(map, this.coordinate);
    }

    public int getAttackValue() {
        return this.attackValue;
    }


    @Override
    public String getIcon() {
        return "\uD83E\uDD81";
    }
}
