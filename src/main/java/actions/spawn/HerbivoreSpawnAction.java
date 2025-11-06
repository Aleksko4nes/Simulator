package actions.spawn;

import actions.SpawnAction;
import entities.Entity;
import entities.dynamics.Herbivore;
import world.Coordinate;

public class HerbivoreSpawnAction extends SpawnAction {
    @Override
    public Entity createEntity() {
        return new Herbivore();
    }
}
