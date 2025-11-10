import actions.Action;
import actions.map_actions.InitMapAction;
import renderer.ConsoleRenderer;
import renderer.Renderer;
import world.WorldMap;


public class Main {

    public static void main(String[] args) {
            WorldMap worldMap = new WorldMap(20, 20);
            Action action = new InitMapAction(worldMap);
            action.perform(worldMap);
                while (true) {
                    Renderer renderer = new ConsoleRenderer();
                    renderer.render(worldMap);
                }

    }
}
