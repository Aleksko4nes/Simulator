import actions.*;
import entities.Entity;
import world.Coordinate;
import world.WorldMap;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Simulation {
    private final WorldMap map;
    private final Random random;

    public Simulation(WorldMap map) {
        this.map = map;
        this.random = new Random();
    }

    public void initMap(int entityCount){
        SpawnAction[] spawnActions = {
                new RockSpawnAction(),
                new GrassSpawnAction(),
                new TreeSpawnAction()
        };

        for (int i = 0; i < entityCount; i++) {
            int x = random.nextInt(map.getWight());
            int y = random.nextInt(map.getHeight());

            Coordinate coordinate = new Coordinate(x, y);

            if (map.getEntity(coordinate) == null) {
                SpawnAction spawnAction = spawnActions[random.nextInt(spawnActions.length)];

                Entity entity = spawnAction.createEntity(coordinate);
                map.setEntity(coordinate, entity);
            } else {
                i--;
            }
        }
    }
}
