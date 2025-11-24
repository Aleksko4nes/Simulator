import java.util.Scanner;

public class StopWithVolatile {

        private static volatile boolean running = true;

        public static void main(String[] args) {

            Thread workerThread = new Thread(() -> {
                int counter = 0;
                while (running) {
                    System.out.println("Работаю... " + counter++);
                    try {
                        Thread.sleep(1000); // Имитация работы
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
                System.out.println("Поток завершил работу");
            });

            workerThread.start();


            Thread scannerThread = new Thread(() -> {
                Scanner scanner = new Scanner(System.in);
                System.out.println("Введите 'Стоп' для остановки:");

                while (running) {
                    String input = scanner.nextLine();
                    if ("Стоп".equalsIgnoreCase(input)) {
                        running = false;
                        System.out.println("Получена команда остановки");
                        break;
                    }
                }
                scanner.close();
            });

            scannerThread.start();

            try {
                workerThread.join();
                scannerThread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println("Программа завершена");
        }
    }
