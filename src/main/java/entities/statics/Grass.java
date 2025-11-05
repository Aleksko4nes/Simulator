package entities.statics;

import entities.Entity;

public class Grass extends Entity {
    public final static int HEAL_VALUE = 5;

    @Override
    public char getIcon() {
        return 'Щ';
    }

}
