@FunctionalInterface
public interface OrderFilter {
    boolean matches(Order order);

    default OrderFilter and(OrderFilter other) {
        return order -> matches(order) && other.matches(order);
    }
}
