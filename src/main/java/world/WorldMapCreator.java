package world;

import java.util.Scanner;

public class WorldMapCreator {
    private final static int MAX_MAP_VALUE = 100;
    private final static int ZERO_POINT = 0;

    public static WorldMap createMap(Scanner scanner) {
        System.out.println("Давайте зададим карте размер ");
        int height = getHeight(scanner);
        int width = getWidth(scanner);
        return new WorldMap(height, width);
    }

    private static int getHeight(Scanner scanner) {
        while (true) {
            System.out.println("Введите высоту:");
            String heightString = scanner.nextLine();
            try {
                int height = Integer.parseInt(heightString);
                if (height >= MAX_MAP_VALUE || height <= ZERO_POINT) {
                    System.out.println("Попробуй что-то от 0 до 100");
                } else {
                    return height;
                }
            } catch (NumberFormatException e) {
                System.out.println("Не шути! Вводи нормально");
            }
        }
    }

    private static int getWidth(Scanner scanner) {
        while (true) {
            System.out.println("Введите ширину: ");
            String stringWidth = scanner.nextLine();
            try {
                int width = Integer.parseInt(stringWidth);
                if (width >= MAX_MAP_VALUE || width <= ZERO_POINT) {
                    System.out.println("Попробуй что-то от 0 до 100");
                } else {
                    return width;
                }
            } catch (NumberFormatException e) {
                System.out.println("Не шути! Вводи нормально");
            }
        }
    }
}
