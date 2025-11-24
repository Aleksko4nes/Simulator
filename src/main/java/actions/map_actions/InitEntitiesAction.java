package actions.map_actions;

import actions.*;
import actions.spawn.*;
import entities.Entity;
import exceptions.InvalidInputException;
import world.Coordinate;
import world.WorldMap;
import java.util.Random;
import java.util.Scanner;

public class InitEntitiesAction implements Action {
    private final WorldMap map;
    private final Random random;
    private final Scanner scanner;

    public InitEntitiesAction(WorldMap map, Scanner scanner) {
        this.map = map;
        this.random = new Random();
        this.scanner = scanner;
    }

    @Override
    public void perform(WorldMap map){
        initStaticItems();
        initCreatures();
    }

    private void initCreatures() {
        int predatorCount = getPredatorCountFromScanner(scanner);
        int herbivoreCount = getHerbivoreCountFromScanner(scanner);

        initHerbivore(herbivoreCount);
        initPredator(predatorCount);
    }

    private void initPredator(int count) {
        SpawnAction spawnPredator = new PredatorSpawnAction();
        for (int i = 0; i < count; i++) {
            int x = random.nextInt(map.getWight());
            int y = random.nextInt(map.getHeight());
            Coordinate coordinate = new Coordinate(x, y);

            if(map.getEntity(coordinate) == null) {
                Entity entity = spawnPredator.createEntity();
                map.setEntity(coordinate, entity);
                entity.setCoordinate(coordinate);
            } else {
                i--;
            }
        }

    }

    private void initHerbivore(int count) {
        SpawnAction spawnHerbivore = new HerbivoreSpawnAction();
        for (int i = 0; i < count; i++) {
            int x = random.nextInt(map.getWight());
            int y = random.nextInt(map.getHeight());
            Coordinate coordinate = new Coordinate(x, y);

            if(map.getEntity(coordinate) == null) {
                Entity entity = spawnHerbivore.createEntity();
                map.setEntity(coordinate, entity);
                entity.setCoordinate(coordinate);
            } else {
                i--;
            }
        }
    }

    private int getHerbivoreCountFromScanner(Scanner scanner) {
        int herbivoreCount;

        while (true) {
            System.out.print("Введите количество Травоядных:");
            String line = scanner.nextLine();

            try {
                herbivoreCount = Integer.parseInt(line);
                if (herbivoreCount <= 0) {
                    throw new InvalidInputException("Введите хотя бы 1 Травоядного");
                } else if (!isValidHerbivoreCount(herbivoreCount)) {
                    throw new InvalidInputException("Слишком много Травоядных на этой карте, давай по-меньше");
                } else {
                    return herbivoreCount;
                }

            } catch (NumberFormatException e) {
                System.out.println("Не валидное число");
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int getPredatorCountFromScanner(Scanner scanner) {
        int predatorCount;

        while (true) {
            System.out.print("Введите количество Хищников:");
            String line = scanner.nextLine();

            try {
                predatorCount = Integer.parseInt(line);
                if (predatorCount <= 0) {
                    throw new InvalidInputException("Введите хотя бы 1 Хищника");
                } else if (!isValidPredatorCount(predatorCount)) {
                    throw new InvalidInputException("Слишком много Хищников на этой карте, давай по-меньше");
                } else {
                    return predatorCount;
                }

            } catch (NumberFormatException e) {
                System.out.println("Не валидное число");
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void initStaticItems() {

        SpawnAction[] spawnActions = {
                new RockSpawnAction(),
                new GrassSpawnAction(),
                new TreeSpawnAction()
        };

        for (int i = 0; i < getSpawnCount(map); i++) {
            int x = random.nextInt(map.getWight());
            int y = random.nextInt(map.getHeight());

            Coordinate coordinate = new Coordinate(x, y);

            if (map.getEntity(coordinate) == null) {
                SpawnAction spawnAction = spawnActions[random.nextInt(spawnActions.length)];

                Entity entity = spawnAction.createEntity();
                map.setEntity(coordinate, entity);
            } else {
                i--;
            }
        }
    }

    private boolean isValidHerbivoreCount(int count) {
        int mapSize = map.getHeight() * map.getWight();
        int maxSpaceRequirement = 5;
        return count < (maxSpaceRequirement * (mapSize / 100));
    }

    private boolean isValidPredatorCount(int count) {
        int mapSize = map.getHeight() * map.getWight();
        int maxSpaceRequirement = 3;

        return count < (maxSpaceRequirement * (mapSize / 100));
    }

    private int getSpawnCount (WorldMap map) {
        int mapSize = map.getHeight() * map.getWight();
        int spaceRequirement = 15;
        return spaceRequirement * (mapSize / 100);
    }
}
