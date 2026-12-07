public class TechnicProduct implements Product {

    private String name;
    private double price;

    public TechnicProduct(String name, double price) {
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
