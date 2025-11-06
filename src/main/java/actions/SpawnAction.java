package actions;

import entities.Entity;
import world.Coordinate;
import world.WorldMap;

import java.util.Random;

public abstract class SpawnAction implements Action {
    public abstract Entity createEntity (Coordinate coordinate);

    @Override
    public void perform(WorldMap map) {
        Random random = new Random();
        Coordinate coordinate = new Coordinate(random.nextInt(map.getWight()), random.nextInt(map.getHeight()));
        if (map.getEntity(coordinate) == null) {
            Entity entity = createEntity(coordinate);
            map.setEntity(coordinate, entity);
        }
    }
}
