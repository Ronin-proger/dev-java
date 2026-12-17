import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Main {

    private static final int STOP_FLOOR = 0;
    private static final int MIN_FLOOR = 1;
    private static final int MAX_FLOOR = 25;

    public static void main(String[] args) {
        Queue<Integer> floors = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);
        Integer previous = null;

        while (true) {
            System.out.println("Ожидаю ввода этажа: (для завершения введите 0)");
            String input = scanner.nextLine().trim();
            int floor;
            try {
                floor = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Нужно ввести номер этажа");
                continue;
            }

            if (floor == STOP_FLOOR) {
//                break;
                floors.add(STOP_FLOOR);
                break;
            }

            if (floor < MIN_FLOOR || floor > MAX_FLOOR) {
                System.out.println("Такого этажа нет в доме");
                continue;
            }

            if (previous != null && previous == floor) {
                System.out.println("Лифт уже едет на этот этаж");
                continue;
            }

            floors.add(floor);
            previous = floor;
        }

        if (floors.isEmpty()) {
            System.out.println("Заявок не было");
        } else {
            System.out.println("Лифт проследовал по следующим этажам:");
            printFloors(floors);
        }

        scanner.close();
    }

    public static void printFloors(Queue<Integer> floors) {
        StringBuilder result = new StringBuilder();
        boolean first = true;
        for (Integer floor : floors) {
            if (!first) {
                result.append(" -> ");
            }
            result.append("этаж ").append(floor);
            first = false;
        }
        System.out.println(result);
    }
}
