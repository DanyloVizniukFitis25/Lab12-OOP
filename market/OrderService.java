import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class OrderService {
    private final List<Order> orders;

    public OrderService(Supplier<List<Order>> source) {
        this.orders = new ArrayList<>(source.get());
    }

    public Order add(String customer, String category, double amount) {
        Order order = new Order(orders.size() + 1, customer, category, amount, Status.NEW);
        orders.add(order);
        return order;
    }

    public void updateStatus(int id, Status status) {
        if (orders.stream().noneMatch(order -> order.id() == id)) {
            throw new IllegalArgumentException("Замовлення не знайдено: " + id);
        }
        orders.replaceAll(order -> order.id() == id
                ? new Order(id, order.customer(), order.category(), order.amount(), status)
                : order);
    }

    public List<Order> getOrders() {
        return List.copyOf(orders);
    }

    public List<Order> find(OrderFilter filter) {
        return orders.stream()
                .filter(filter::matches)
                .collect(Collectors.toList());
    }

    public long count(OrderFilter filter) {
        return orders.stream()
                .filter(filter::matches)
                .count();
    }

    public List<Order> sortedByAmount() {
        return orders.stream()
                .sorted(Comparator.comparingDouble(Order::amount).reversed())
                .collect(Collectors.toList());
    }

    public double totalRevenue() {
        Predicate<Order> active = order -> order.status() != Status.CANCELLED;
        return orders.stream()
                .filter(active)
                .map(Order::amount)
                .reduce(0.0, Double::sum);
    }

    public Map<String, Double> revenueByCategory() {
        return orders.stream()
                .filter(order -> order.status() != Status.CANCELLED)
                .collect(Collectors.groupingBy(Order::category, TreeMap::new,
                        Collectors.summingDouble(Order::amount)));
    }

    public <R> List<R> mapDistinct(Function<Order, R> mapper) {
        return orders.stream()
                .map(mapper)
                .distinct()
                .collect(Collectors.toList());
    }

    public Optional<Order> mostExpensive() {
        return orders.stream()
                .max(Comparator.comparingDouble(Order::amount));
    }

    public double applyDiscount(Order order, BiFunction<Double, Double, Double> rule, double percent) {
        return rule.apply(order.amount(), percent);
    }

    public void forEach(Consumer<Order> action) {
        orders.forEach(action);
    }
}
