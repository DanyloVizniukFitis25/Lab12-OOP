import java.util.List;
import java.util.Map;

public class ShopFacade {
    private final Category catalog;
    private final OrderService service;

    public ShopFacade(Category catalog, OrderService service) {
        this.catalog = catalog;
        this.service = service;
    }

    public int placeOrder(String customer, String itemName) {
        for (CatalogComponent section : catalog.getChildren()) {
            CatalogComponent item = section.find(itemName);
            if (item != null && item.isSellable()) {
                return service.add(customer, section.getName(), item.getPrice()).id();
            }
        }
        throw new IllegalArgumentException("Товар недоступний: " + itemName);
    }

    public void pay(int orderId) {
        service.updateStatus(orderId, Status.PAID);
    }

    public void ship(int orderId) {
        service.updateStatus(orderId, Status.SHIPPED);
    }

    public void cancel(int orderId) {
        service.updateStatus(orderId, Status.CANCELLED);
    }

    public String showCatalog() {
        return catalog.describe("");
    }

    public List<Order> getOrders() {
        return service.getOrders();
    }

    public double totalRevenue() {
        return service.totalRevenue();
    }

    public Map<String, Double> revenueByCategory() {
        return service.revenueByCategory();
    }
}
