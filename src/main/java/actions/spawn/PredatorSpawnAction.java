package actions.spawn;

import actions.SpawnAction;
import entities.Entity;
import entities.dynamics.Predator;

public class PredatorSpawnAction extends SpawnAction {
    @Override
    public Entity createEntity() {
        return new Predator();
    }
}
