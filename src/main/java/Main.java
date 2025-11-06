import renderer.ConsoleRenderer;
import renderer.Renderer;
import world.WorldMap;

public class Main {
    public static void main(String[] args) {
        WorldMap worldMap = new WorldMap(20, 20);
        Simulation simulation = new Simulation(worldMap);
        simulation.initMap(10);
        Renderer renderer = new ConsoleRenderer();
        renderer.render(worldMap);
    }
}
