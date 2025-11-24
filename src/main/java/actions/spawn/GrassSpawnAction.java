package actions.spawn;

import actions.SpawnAction;
import entities.Entity;
import entities.statics.Grass;

public class GrassSpawnAction extends SpawnAction {
    @Override
    public Entity createEntity() {
        return new Grass();
    }
}
