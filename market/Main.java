import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Supplier<List<Order>> source = ArrayList::new;

        OrderService service = new OrderService(source);
        ShopFacade shop = new ShopFacade(DemoData.catalog(), service);
        DemoData.fill(shop);

        System.out.println("=== Каталог ===");
        System.out.print(shop.showCatalog());

        Consumer<Order> printer = order -> System.out.printf("#%d %-10s %-10s %9.2f %s%n",
                order.id(), order.customer(), order.category(), order.amount(), order.status());

        System.out.println("\n=== Усі замовлення ===");
        service.forEach(printer);

        OrderFilter paid = order -> order.status() == Status.PAID;
        OrderFilter expensive = order -> order.amount() > 10000;

        System.out.println("\n=== Оплачені замовлення ===");
        service.find(paid).forEach(printer);

        System.out.println("\nДорогих замовлень: " + service.count(expensive));
        System.out.println("Дорогих та оплачених: " + service.count(expensive.and(paid)));

        System.out.println("\n=== Сортування за сумою ===");
        service.sortedByAmount().forEach(printer);

        System.out.printf("%nЗагальний дохід: %.2f%n", service.totalRevenue());
        System.out.println("Дохід за категоріями: " + service.revenueByCategory());

        Function<Order, String> toCustomer = Order::customer;
        System.out.println("Клієнти: " + service.mapDistinct(toCustomer));

        service.mostExpensive().ifPresent(order -> {
            System.out.print("Найдорожче: ");
            printer.accept(order);
        });

        BiFunction<Double, Double, Double> discount = (amount, percent) -> amount * (1 - percent / 100);
        Order first = service.getOrders().get(0);
        System.out.printf("Ціна #1 зі знижкою 10%%: %.2f%n", service.applyDiscount(first, discount, 10));

        System.out.println("\n=== Багатопотокова обробка ===");
        double total = new ParallelProcessor().parallelTotal(service.getOrders(), 4);
        System.out.printf("Сума з усіх потоків: %.2f%n", total);

        System.out.println("\n=== Синхронізація ===");
        new SyncDemo().run(4, 10_000);

        System.out.println("\n=== Виробник-споживач ===");
        new ProducerConsumer().run(service.getOrders());
        System.out.println("Роботу завершено");
    }
}
