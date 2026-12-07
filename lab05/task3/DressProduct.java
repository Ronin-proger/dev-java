public class DressProduct implements Product {

    private String name;
    private double price;

    public DressProduct(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public String toString() {
        return name + " (" + price + " руб.)";
    }
}
