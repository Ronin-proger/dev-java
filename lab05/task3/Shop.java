public class Shop<Commodity extends Product> {

    private Commodity[] cart;
    private int size;

    public Shop(int capacity) {
        cart = (Commodity[]) new Product[capacity];
        size = 0;
    }

    public void add(Commodity item) {
        if (size >= cart.length) {
            System.out.println("Корзина заполнена");
            return;
        }
        cart[size] = item;
        size++;
        System.out.println("Добавлено: " + item);
    }

    public void printCart() {
        if (size == 0) {
            System.out.println("Корзина пуста");
            return;
        }
        double sum = 0;
        System.out.println("Корзина:");
        for (int i = 0; i < size; i++) {
            System.out.println((i + 1) + ". " + cart[i]);
            sum += cart[i].getPrice();
        }
        System.out.println("Итого: " + sum + " руб.");
    }
}
