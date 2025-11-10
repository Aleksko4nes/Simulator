package entities.statics;

import entities.Entity;
import entities.Food;
import world.Coordinate;
import world.WorldMap;

public class Grass extends Entity implements Food {
    private final int healingValue;

    public Grass() {
        this.healingValue = 5;
    }

    public Coordinate getCoordinate() {
        return this.coordinate;
    }

    public int getHealingValue() {
        return healingValue;
    }

    @Override
    public String getIcon() {
        return "\uD83C\uDF3E";
    }

}
