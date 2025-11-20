package entities;

import world.WorldMap;

public interface Food {
    void die(WorldMap map);
    int getHealthPoint();
    void setHealthPoint(int value);
}
