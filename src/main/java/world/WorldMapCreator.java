package world;

import java.util.Scanner;

public class WorldMapCreator {
    public static WorldMap createMap() {
        Scanner scanner = new Scanner(System.in);
            int MAX_MAP_VALUE = 100;
            int ZERO_POINT = 0;

            System.out.println("Давайте зададим карте размер: ");
            int height = 0;
            int width = 0 ;
            boolean isValid = false;

            while (!isValid) {
                System.out.println("Введите высоту:");
                String heightString = scanner.nextLine();
                try {
                    height = Integer.parseInt(heightString);
                    if (height >= MAX_MAP_VALUE || height <= ZERO_POINT) {
                        System.out.println("Попробуй что-то от 0 до 100");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Не шути! Вводи нормально");
                }

                System.out.println("Введите ширину: ");
                String stringWidth = scanner.nextLine();
                try {
                    width = Integer.parseInt(stringWidth);
                    if (width >= MAX_MAP_VALUE || width <= ZERO_POINT) {
                        System.out.println("Попробуй что-то от 0 до 100");
                    }
                    isValid = true;

                } catch (NumberFormatException e) {
                    System.out.println("Не шути! Вводи нормально");
                }
                finally {
                    scanner.close();
                }
            }
            return new WorldMap(height, width);
    }
}
