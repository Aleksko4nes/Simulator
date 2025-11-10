package entities;

import world.Coordinate;
import world.WorldMap;

public interface MovableEntity {
    void makeMove(WorldMap map);
    Coordinate getCoordinate();
    void setCoordinate(Coordinate coordinate);
}
