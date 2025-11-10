package entities;

import world.Coordinate;

public abstract class Entity {
    protected Coordinate coordinate;
    public abstract String getIcon();

    public Coordinate getCoordinate() {
        return this.coordinate;
    }
    public void setCoordinate(Coordinate coordinate){
        this.coordinate = coordinate;
    }
}
