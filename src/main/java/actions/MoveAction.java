package actions;

import entities.MovableEntity;
import entities.dynamics.Herbivore;
import entities.dynamics.Predator;
import world.WorldMap;

import java.util.List;

public class MoveAction implements Action {

    @Override
    public void perform(WorldMap map) {
        makePredatorMove(map);
        makeHerbivoreMove(map);
    }

    private void makeHerbivoreMove(WorldMap map) {
        List<MovableEntity> movableEntities = map.getMovableEntities();
        for (MovableEntity entity : movableEntities) {
            if (entity instanceof Herbivore) {
                entity.makeMove(map);
            }
        }
    }

    private void makePredatorMove(WorldMap map) {
        List<MovableEntity> movableEntities = map.getMovableEntities();
        for (MovableEntity entity : movableEntities) {
            if (entity instanceof Predator) {
                entity.makeMove(map);
            }
        }

    }
}
