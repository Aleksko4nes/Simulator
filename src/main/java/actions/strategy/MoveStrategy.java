package actions.strategy;

import world.Coordinate;
import world.WorldMap;

public interface MoveStrategy {
    Coordinate getMove(WorldMap worldMap, Coordinate coordinate);
}
