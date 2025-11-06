package actions.spawn;

import actions.SpawnAction;
import entities.Entity;
import entities.statics.Rock;
import world.Coordinate;

public class RockSpawnAction extends SpawnAction {
    @Override
    public Entity createEntity() {
        return new Rock();
    }
}
