import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Выберите магазин:");
        System.out.println("1. Техника");
        System.out.println("2. Еда");
        System.out.println("3. Одежда");
        int type = Integer.parseInt(scanner.nextLine().trim());

        if (type == 1) {
            runTechnic(scanner);
        } else if (type == 2) {
            runFood(scanner);
        } else if (type == 3) {
            runDress(scanner);
        } else {
            System.out.println("Неизвестный тип магазина");
        }

        scanner.close();
    }

    private static void runTechnic(Scanner scanner) {
        Shop<TechnicProduct> shop = new Shop<>(10);
        TechnicProduct[] catalog = {
                new TechnicProduct("Наушники", 2500),
                new TechnicProduct("Мышь", 1200),
                new TechnicProduct("Клавиатура", 3400)
        };
        menu(scanner, shop, catalog);
    }

    private static void runFood(Scanner scanner) {
        Shop<FoodProduct> shop = new Shop<>(10);
        FoodProduct[] catalog = {
                new FoodProduct("Хлеб", 50),
                new FoodProduct("Молоко", 90),
                new FoodProduct("Сыр", 320)
        };
        menu(scanner, shop, catalog);
    }

    private static void runDress(Scanner scanner) {
        Shop<DressProduct> shop = new Shop<>(10);
        DressProduct[] catalog = {
                new DressProduct("Футболка", 990),
                new DressProduct("Джинсы", 2790),
                new DressProduct("Куртка", 5490)
        };
        menu(scanner, shop, catalog);
    }

    private static <T extends Product> void menu(Scanner scanner, Shop<T> shop, T[] catalog) {
        while (true) {
            System.out.println("1. Показать товары");
            System.out.println("2. Добавить в корзину");
            System.out.println("3. Показать корзину");
            System.out.println("0. Выход");
            String choice = scanner.nextLine().trim();

            if (choice.equals("0")) {
                break;
            }
            if (choice.equals("1")) {
                for (int i = 0; i < catalog.length; i++) {
                    System.out.println((i + 1) + ". " + catalog[i]);
                }
            } else if (choice.equals("2")) {
                System.out.println("Номер товара:");
                int index = Integer.parseInt(scanner.nextLine().trim()) - 1;
                if (index < 0 || index >= catalog.length) {
                    System.out.println("Нет такого товара");
                } else {
                    shop.add(catalog[index]);
                }
            } else if (choice.equals("3")) {
                shop.printCart();
            } else {
                System.out.println("Неизвестная команда");
            }
        }
    }
}
