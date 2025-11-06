package actions;

import entities.Entity;
import entities.statics.Grass;
import world.Coordinate;

public class GrassSpawnAction extends SpawnAction{
    @Override
    public Entity createEntity(Coordinate coordinate) {
        return new Grass();
    }
}
