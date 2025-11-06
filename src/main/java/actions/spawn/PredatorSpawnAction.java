package actions.spawn;

import actions.SpawnAction;
import entities.Entity;
import entities.dynamics.Predator;
import world.Coordinate;

public class PredatorSpawnAction extends SpawnAction {
    @Override
    public Entity createEntity() {
        return new Predator();
    }
}
