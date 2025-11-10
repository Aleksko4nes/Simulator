import actions.Action;
import renderer.Renderer;
import world.WorldMap;

import java.util.List;

public class Simulation {
    private WorldMap map;
    private int turnCount;
    private Renderer renderer;
    private List<Action> initActions;
    private List<Action> turnActions;
}
