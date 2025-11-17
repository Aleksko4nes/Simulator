package renderer;

import entities.Entity;
import entities.dynamics.Herbivore;
import entities.dynamics.Predator;
import entities.statics.Grass;
import entities.statics.Rock;
import entities.statics.Tree;
import world.Coordinate;
import world.WorldMap;

public class ConsoleRenderer implements Renderer {

    @Override
    public void render(WorldMap map) {
        for (int y = 0; y < map.getHeight(); y++) {
            for (int x = 0; x < map.getWight(); x++) {
                Coordinate coordinate = new Coordinate(x, y);
                Entity entity = map.getEntity(coordinate);
                if (entity == null) {
                    System.out.print("\uD83D\uDFEB");
                } else {
                    System.out.print(entity.getIcon());
                }
            }
            System.out.println();
        }
    }
}
