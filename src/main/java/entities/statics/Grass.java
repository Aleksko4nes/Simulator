package entities.statics;

import entities.Entity;
import entities.Food;
import world.Coordinate;
import world.WorldMap;

public class Grass extends Entity implements Food {
    private Coordinate coordinate;
    private final static int HEALING_VALUE = 5;

    @Override
    public void die(WorldMap map) {
        if (!(map.getEntity(this.coordinate) == null)) {
            map.setEntity(this.coordinate, null);
        }
    }

    @Override
    public String getIcon() {
        return "\uD83C\uDF3E";
    }

}
