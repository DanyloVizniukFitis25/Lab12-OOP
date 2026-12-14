public abstract class CatalogComponent {
    private final String name;

    protected CatalogComponent(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double getPrice();

    public abstract String describe(String indent);

    public boolean isSellable() {
        return true;
    }

    public int countItems() {
        return 1;
    }

    public void add(CatalogComponent component) {
        throw new UnsupportedOperationException(name + " не може містити інші елементи");
    }

    public void remove(CatalogComponent component) {
        throw new UnsupportedOperationException(name + " не містить інших елементів");
    }

    public CatalogComponent find(String target) {
        return name.equals(target) ? this : null;
    }
}
