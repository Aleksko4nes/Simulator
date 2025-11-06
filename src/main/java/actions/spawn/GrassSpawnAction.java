package actions.spawn;

import actions.SpawnAction;
import entities.Entity;
import entities.statics.Grass;
import world.Coordinate;

public class GrassSpawnAction extends SpawnAction {
    @Override
    public Entity createEntity() {
        return new Grass();
    }
}
