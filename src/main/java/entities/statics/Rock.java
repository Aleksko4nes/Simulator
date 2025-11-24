package entities.statics;

import entities.Entity;
import entities.Obstacle;

public class Rock extends Entity implements Obstacle {
    @Override
    public String getIcon() {
        return "\uD83C\uDFD4️";
    }
}
