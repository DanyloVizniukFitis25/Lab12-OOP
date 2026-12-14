public class DigitalProduct extends CatalogComponent {
    private final double price;
    private final String downloadLink;

    public DigitalProduct(String name, double price, String downloadLink) {
        super(name);
        this.price = price;
        this.downloadLink = downloadLink;
    }

    public String getDownloadLink() {
        return downloadLink;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String describe(String indent) {
        return String.format("%s- %s (цифровий товар): %.2f грн%n", indent, getName(), price);
    }
}
