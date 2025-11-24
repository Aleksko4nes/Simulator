package actions.spawn;

import actions.SpawnAction;
import entities.Entity;
import entities.statics.Rock;

public class RockSpawnAction extends SpawnAction {
    @Override
    public Entity createEntity() {
        return new Rock();
    }
}
