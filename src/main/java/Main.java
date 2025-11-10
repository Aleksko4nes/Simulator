import actions.Action;
import actions.MoveAction;
import actions.map_actions.InitMapAction;
import renderer.ConsoleRenderer;
import renderer.Renderer;
import world.WorldMap;


public class Main {

    public static void main(String[] args) {
            WorldMap worldMap = new WorldMap(20, 20);
            Action action = new InitMapAction(worldMap);
            action.perform(worldMap);
            Action move = new MoveAction();
        for (int i = 0; i < 3; i++) {


            Renderer renderer = new ConsoleRenderer();
            renderer.render(worldMap);
            move.perform(worldMap);
            System.out.println();
            System.out.println();
            System.out.println();

        }

    }
}
