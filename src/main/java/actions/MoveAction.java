package actions;

import entities.MovableEntity;
import world.WorldMap;

public abstract class MoveAction implements Action {

    @Override
    public void perform(WorldMap map) {
        for (MovableEntity entity : map.getMovableEntities()) {
            entity.makeMove(map);
        }
    }
}
