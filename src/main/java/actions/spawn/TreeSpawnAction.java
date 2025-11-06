package actions.spawn;

import actions.SpawnAction;
import entities.Entity;
import entities.statics.Tree;
import world.Coordinate;

public class TreeSpawnAction extends SpawnAction {
    @Override
    public Entity createEntity() {
        return new Tree();
    }
}
