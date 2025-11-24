package entities.statics;

import entities.Entity;
import entities.Obstacle;

public class Tree extends Entity implements Obstacle {
    @Override
    public String getIcon() {
        return "\uD83C\uDF33";
    }
}
