import java.util.ArrayList;
import java.util.List;

public class ParallelProcessor {
    public double parallelTotal(List<Order> orders, int threadCount) throws InterruptedException {
        double[] results = new double[threadCount];
        List<Thread> threads = new ArrayList<>();
        int chunk = (orders.size() + threadCount - 1) / threadCount;

        for (int i = 0; i < threadCount; i++) {
            int index = i;
            int from = Math.min(i * chunk, orders.size());
            int to = Math.min(from + chunk, orders.size());
            Thread thread = new Thread(() -> {
                results[index] = orders.subList(from, to).stream()
                        .filter(order -> order.status() != Status.CANCELLED)
                        .mapToDouble(Order::amount)
                        .sum();
                System.out.printf("%s обробив замовлення %d..%d: %.2f%n",
                        Thread.currentThread().getName(), from + 1, to, results[index]);
            }, "Потік-" + (i + 1));
            threads.add(thread);
            thread.start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        double total = 0;
        for (double result : results) {
            total += result;
        }
        return total;
    }
}
