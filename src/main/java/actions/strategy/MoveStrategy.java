package actions.strategy;

import world.Coordinate;
import world.WorldMap;

public interface MoveStrategy {
    void makeMove(WorldMap worldMap, Coordinate coordinate);
}
