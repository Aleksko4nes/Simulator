package entities.statics;

import entities.Entity;
import entities.Food;
import world.WorldMap;

public class Grass extends Entity implements Food {

    private final static int HEALING_VALUE = 5;

    public static int getHealingValue() {
        return HEALING_VALUE;
    }

    @Override
    public void die(WorldMap map) {
        map.deleteEntity(this.getCoordinate());
    }

    @Override
    public String getIcon() {
        return "\uD83C\uDF3E";
    }
}
