import actions.Action;
import actions.MoveAction;
import actions.map_actions.InitEntitiesAction;
import renderer.ConsoleRenderer;
import renderer.Renderer;
import world.WorldMap;


public class Main {

    public static void main(String[] args) {
        Simulation simulation = new Simulation();
        simulation.startSimulation();
    }
}
