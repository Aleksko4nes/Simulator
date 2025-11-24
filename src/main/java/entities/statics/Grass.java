package entities.statics;

import config.Config;
import entities.Entity;
import entities.Food;
import world.WorldMap;

public class Grass extends Entity implements Food {

    private final int healthValue;

    public Grass() {
        this.healthValue = Config.GRASS_HEALTH_VALUE;
    }

    @Override
    public void die(WorldMap map) {
        map.deleteEntity(this.getCoordinate());
    }

    @Override
    public int getHealthPoint() {
        return healthValue;
    }

    @Override
    public void setHealthPoint(int i) {}

    @Override
    public String getIcon() {
        return "\uD83C\uDF3E";
    }

}
