import java.util.ArrayList;
import java.util.List;

public class Category extends CatalogComponent {
    private final List<CatalogComponent> children = new ArrayList<>();

    public Category(String name) {
        super(name);
    }

    public List<CatalogComponent> getChildren() {
        return List.copyOf(children);
    }

    @Override
    public void add(CatalogComponent component) {
        children.add(component);
    }

    @Override
    public void remove(CatalogComponent component) {
        children.remove(component);
    }

    @Override
    public boolean isSellable() {
        return false;
    }

    @Override
    public double getPrice() {
        return children.stream()
                .mapToDouble(CatalogComponent::getPrice)
                .sum();
    }

    @Override
    public int countItems() {
        return children.stream()
                .mapToInt(CatalogComponent::countItems)
                .sum();
    }

    @Override
    public CatalogComponent find(String target) {
        if (getName().equals(target)) {
            return this;
        }
        for (CatalogComponent child : children) {
            CatalogComponent found = child.find(target);
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    @Override
    public String describe(String indent) {
        StringBuilder text = new StringBuilder(
                String.format("%s+ %s (товарів: %d, разом: %.2f грн)%n", indent, getName(), countItems(), getPrice()));
        for (CatalogComponent child : children) {
            text.append(child.describe(indent + "    "));
        }
        return text.toString();
    }
}
