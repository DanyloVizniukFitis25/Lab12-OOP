public class Bundle extends Category {
    private final double discountPercent;

    public Bundle(String name, double discountPercent) {
        super(name);
        this.discountPercent = discountPercent;
    }

    @Override
    public double getPrice() {
        return super.getPrice() * (1 - discountPercent / 100);
    }

    @Override
    public boolean isSellable() {
        return true;
    }

    @Override
    public int countItems() {
        return 1;
    }

    @Override
    public String describe(String indent) {
        StringBuilder text = new StringBuilder(
                String.format("%s* %s (знижка %.0f%%): %.2f грн%n", indent, getName(), discountPercent, getPrice()));
        for (CatalogComponent child : getChildren()) {
            text.append(child.describe(indent + "    "));
        }
        return text.toString();
    }
}
