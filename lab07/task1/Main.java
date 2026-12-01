import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();

            if (choice.equals("0")) {
                break;
            }

            if (choice.equals("1")) {
                System.out.println("Введите задачу для планирования:");
                String task = scanner.nextLine().trim();
                if (task.isEmpty()) {
                    System.out.println("Пустую задачу добавить нельзя");
                } else {
                    tasks.add(task);
                }
            } else if (choice.equals("2")) {
                printTasks(tasks);
            } else if (choice.equals("3")) {
                System.out.println("Введите номер задачи для удаления:");
                String input = scanner.nextLine().trim();
                int number;
                try {
                    number = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Нужно ввести номер задачи");
                    continue;
                }
                if (number < 1 || number > tasks.size()) {
                    System.out.println("Нет задачи с таким номером");
                } else {
                    tasks.remove(number - 1);
                }
            } else {
                System.out.println("Неизвестное действие");
            }
        }

        scanner.close();
    }

    public static void printMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1. Добавить задачу");
        System.out.println("2. Вывести список задач");
        System.out.println("3. Удалить задачу");
        System.out.println("0. Выход");
    }

    public static void printTasks(ArrayList<String> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("Список задач пуст");
            return;
        }
        System.out.println("Список задач:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }
}
