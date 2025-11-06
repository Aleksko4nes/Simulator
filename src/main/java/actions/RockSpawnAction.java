package actions;

import entities.Entity;
import entities.statics.Rock;
import world.Coordinate;

public class RockSpawnAction extends SpawnAction{
    @Override
    public Entity createEntity(Coordinate coordinate) {
        return new Rock();
    }
}
