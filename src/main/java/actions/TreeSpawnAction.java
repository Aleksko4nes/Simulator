package actions;

import entities.Entity;
import entities.statics.Tree;
import world.Coordinate;

public class TreeSpawnAction extends SpawnAction{
    @Override
    public Entity createEntity(Coordinate coordinate) {
        return new Tree();
    }
}
