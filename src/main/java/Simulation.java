import actions.Action;
import actions.MoveAction;
import actions.map_actions.InitEntitiesAction;
import renderer.ConsoleRenderer;
import renderer.Renderer;
import world.WorldMap;
import world.WorldMapCreator;

import java.util.List;

public class Simulation {
    private WorldMap map;
    private int turnCount;
    private final Renderer renderer = new ConsoleRenderer();
    private final List<Action> initActions;
    private final List<Action> turnActions;

    public Simulation() {
        this.map = WorldMapCreator.createMap();
        this.initActions = List.of(new InitEntitiesAction(map));
        this.turnActions = List.of(new MoveAction());
    }

    public void startSimulation() {
        initMap();
        while (true) {
            {
                makeTurn();
                renderer.render(map);
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }
        }
    }

    private void makeTurn() {
            for (Action action : turnActions) {
                action.perform(map);
                System.out.println();
        }
    }

    private void initMap() {
        for (Action action : initActions) {
            action.perform(map);
            renderer.render(map);
        }
    }
}
