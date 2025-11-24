package entities.statics;

import config.Config;
import entities.Entity;
import entities.Food;
import world.WorldMap;

public class Grass extends Entity implements Food {

    private final int healthValue;
    private final int healingValue;

    public Grass() {
        this.healthValue = Config.GRASS_HEALTH_VALUE;
        this.healingValue = Config.GRASS_HEALING_VALUE;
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
