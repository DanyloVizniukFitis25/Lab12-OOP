import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProducerConsumer {
    private static final Order STOP = new Order(-1, "", "", 0, Status.CANCELLED);

    public void run(List<Order> orders) throws InterruptedException {
        BlockingQueue<Order> queue = new ArrayBlockingQueue<>(3);

        Thread producer = new Thread(() -> {
            try {
                for (Order order : orders) {
                    queue.put(order);
                    System.out.println("Виробник додав замовлення #" + order.id());
                }
                queue.put(STOP);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                Order order;
                while ((order = queue.take()) != STOP) {
                    System.out.println("Споживач обробив замовлення #" + order.id());
                    Thread.sleep(50);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();
    }
}
