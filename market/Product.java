public class Product extends CatalogComponent {
    private final double price;

    public Product(String name, double price) {
        super(name);
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String describe(String indent) {
        return String.format("%s- %s: %.2f грн%n", indent, getName(), price);
    }
}
