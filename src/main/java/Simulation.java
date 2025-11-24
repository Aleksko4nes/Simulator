import actions.Action;
import actions.MoveAction;
import actions.map_actions.InitEntitiesAction;
import renderer.ConsoleRenderer;
import renderer.Renderer;
import world.WorldMap;
import world.WorldMapCreator;

import java.util.List;
import java.util.Scanner;

public class Simulation {
    private final static String MAKE_TURN = "1";
    private final static String INFINITY_LOOP = "2";
    private final static String EXIT = "3";

    private final Scanner scanner = new Scanner(System.in);
    private final WorldMap map;
    private final Renderer renderer = new ConsoleRenderer();
    private final List<Action> initActions;
    private final List<Action> turnActions;
    private volatile boolean running = true;

    public Simulation() {
        System.out.println("========Welcome to Simulation========");
        this.map = WorldMapCreator.createMap(scanner);
        this.initActions = List.of(new InitEntitiesAction(map, scanner));
        this.turnActions = List.of(new MoveAction());
    }

    public void startSimulation() {
        initMap();
        System.out.println("Теперь, когда карта создана, мы можем выбрать действие!");
        printActions();

        while (true) {

            String input = scanner.nextLine();

            switch (input) {
                case MAKE_TURN:
                    makeTurn();
                    printActions();
                    continue;
                case INFINITY_LOOP:
                    startInfinityLoop();
                    continue;
                case EXIT:
                    exit();
                    return;
                default:
                    System.out.println("Введите 1, 2 или 3");
            }
        }
    }

    private void startInfinityLoop() {
        running = true;
        System.out.println("Автономная симуляция запущена. Введите 'Стоп' для остановки.");

        Thread stopThread = new Thread(() -> {
            while (running) {
                String input = scanner.nextLine();
                if (input.equalsIgnoreCase("Стоп")) {
                    running = false;
                    System.out.println("Останавливаю симуляцию...");
                    renderer.render(map);
                    printActions();
                }
            }
        });
        stopThread.start();

        while (running) {
            makeTurn();
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        try {
            stopThread.join(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void exit() {
        System.out.println("Выход...");
        scanner.close();
    }

    private void makeTurn() {
        for (Action action : turnActions) {
            action.perform(map);
        }
        renderer.render(map);
        System.out.println();
    }

    private void initMap() {
        System.out.println("Надо заселить карту животными!");
        for (Action action : initActions) {
            action.perform(map);
        }
        renderer.render(map);
    }

    private void printActions() {
        System.out.println("""
                1 - Сделать ход
                2 - Запустить симуляцию в автономном режиме
                3 - Выйти из симуляции
                """);
    }

}
